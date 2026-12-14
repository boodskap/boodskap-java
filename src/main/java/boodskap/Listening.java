// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/** What {@code onCommand} returns. {@code stop()} stops listening. */
public final class Listening {
    /** Wakes the listener: ask now, or stop. */
    private static final Object WAKE = new Object();

    private final Client client;
    private final Core.Commands commands;
    private final CommandHandler handler;
    private final double every;
    private volatile boolean stopped;
    /** What the held connection hands over, and WAKE. */
    private final LinkedBlockingQueue<Object> rows = new LinkedBlockingQueue<>();
    private final Held held;
    private final Thread thread;

    Listening(Client client, Core.Commands commands, CommandHandler handler, double every, boolean hold) {
        this.client = client;
        this.commands = commands;
        this.handler = handler;
        this.every = Math.max(0.1, every);
        this.held = hold ? new Held(client.http, commands.socketUrl, commands.token, client.timeout, client.retry, client.maxRetry, rows::add, () -> rows.add(WAKE)) : null;
        this.thread = new Thread(this::listen, "boodskap-commands");
        this.thread.setDaemon(true);
        this.thread.start();
    }

    /**
     * Stop listening, and return when it has: a question already on its way is answered, and every command
     * that was taken is run, never taken and then forgotten. A command asked from now on waits for the next
     * {@code onCommand}.
     */
    public void stop() {
        stopped = true;
        if (held != null) held.stop();
        rows.add(WAKE);
        if (thread != Thread.currentThread()) {
            try {
                thread.join(Math.round((client.timeout * 2 + 3) * 1000));
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void listen() {
        double wait = every;
        while (!stopped) {
            try {
                if (held != null && held.ready()) {
                    // Commands come by themselves; what was done is still told.
                    commands.answer();
                } else {
                    round();
                }
                wait = every;
            } catch (ProblemException never) {
                // A wrong token, no such Space: this will never work, so stop asking.
                stopped = true;
                client.tell(never);
                break;
            } catch (IOException away) {
                wait = Core.longer(wait, client.retry, client.maxRetry);
            }
            handed(wait);
        }
        // Stopped: what the connection handed over before it said goodbye is still run.
        if (held != null) held.stop();
        handed(0);
        commands.answer();
    }

    /** Do what the held connection handed over; wait up to `wait` seconds for the first. */
    private void handed(double wait) {
        try {
            Object row = wait > 0 && !stopped ? rows.poll(Math.round(wait * 1000), TimeUnit.MILLISECONDS) : rows.poll();
            while (row != null) {
                if (row != WAKE) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> command = (Map<String, Object>) row;
                    run(command);
                    commands.answer();
                }
                row = rows.poll();
            }
        } catch (InterruptedException interrupted) {
            stopped = true;
        }
    }

    private void run(Map<String, Object> row) {
        Command command = commands.take(row);
        if (command == null) return;
        try {
            handler.handle(command);
        } catch (Exception why) {
            client.tell(Core.notDone(command, why));
            return;
        }
        commands.done(command);
    }

    private void round() throws IOException {
        commands.answer();
        // What was taken is run, also when stop() came while the question was on its way.
        for (Map<String, Object> row : commands.ask()) run(row);
        commands.answer();
    }
}
