// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.io.IOException;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.Consumer;

/**
 * A Thing that sends. Make one with {@link Boodskap#connect(String, String)}.
 *
 * <p>{@code send} returns at once; one background thread delivers in order.
 */
public final class Client implements AutoCloseable {
    final HttpClient http;
    final double retry;
    final double maxRetry;
    final double timeout;
    private final String url;
    private final String token;
    private final String address;
    private final String asThing;
    private final int queueSize;
    private final Consumer<ProblemException> onProblem;
    private final ArrayDeque<Core.Item> queue = new ArrayDeque<>();
    private final Object lock = new Object();
    private boolean closed;
    private Core.Item sending;
    private Thread worker;
    private Core.Commands commands;
    private Listening listening;
    private final Thread atExit;

    Client(String address, String token, Options options) {
        this.url = Core.messagesUrl(address, options.thing);
        this.token = Core.checkToken(token);
        this.address = address;
        this.asThing = options.thing;
        this.queueSize = Math.max(1, options.queueSize);
        this.retry = Core.seconds(options.retry);
        this.maxRetry = Core.seconds(options.maxRetry);
        this.timeout = Core.seconds(options.timeout);
        this.onProblem = options.onProblem;
        this.http = Core.http(this.timeout);
        // A short program that ends right after `send` still delivers what it queued.
        this.atExit = new Thread(() -> {
            if (pending() > 0) flush(Duration.ofSeconds(10));
        }, "boodskap-exit");
        try {
            Runtime.getRuntime().addShutdownHook(atExit);
        } catch (IllegalStateException ending) {
            // The program is already ending.
        }
    }

    /**
     * Queue a message and return at once. Every name becomes a Signal of the Thing. The future gives what
     * the API made of it, or fails with why it was not taken ({@link LimitException}, {@link ProblemException}).
     */
    public CompletableFuture<Map<String, Object>> send(Map<String, ?> values) {
        return queue(values);
    }

    /** A message as text: {@code "temperature=21.5"}, a CSV line, or JSON you wrote yourself. */
    public CompletableFuture<Map<String, Object>> send(String text) {
        return queue(text);
    }

    /** A bare number: it becomes the Signal "value". */
    public CompletableFuture<Map<String, Object>> send(Number value) {
        return queue(value);
    }

    /**
     * Send, and wait for the API's answer. Throws {@link LimitException} at a limit of the plan and
     * {@link ProblemException} when the message will never be taken. While the network is away it waits.
     */
    public Map<String, Object> sendNow(Map<String, ?> values) {
        try {
            return queue(values).join();
        } catch (CompletionException failed) {
            if (failed.getCause() instanceof ProblemException) throw (ProblemException) failed.getCause();
            throw failed;
        }
    }

    private CompletableFuture<Map<String, Object>> queue(Object values) {
        Core.Item item;
        try {
            item = new Core.Item(values);
        } catch (ProblemException nothing) {
            return CompletableFuture.failedFuture(nothing);
        } catch (IllegalArgumentException notJson) {
            return CompletableFuture.failedFuture(new ProblemException(notJson.getMessage()));
        }
        Core.Item dropped;
        synchronized (lock) {
            if (closed) return CompletableFuture.failedFuture(new ProblemException("This client is closed."));
            queue.addLast(item);
            dropped = queue.size() > queueSize ? queue.removeFirst() : null;
            if (worker == null || !worker.isAlive()) {
                worker = new Thread(this::work, "boodskap-send");
                worker.setDaemon(true);
                worker.start();
            }
            lock.notifyAll();
        }
        if (dropped != null) fail(dropped, new ProblemException("Dropped: too many messages were waiting to be sent."));
        return item.future;
    }

    /**
     * Do what the Space asks. The handler is called for each command, in order: {@code command.name()} and
     * {@code command.value()} (null for a plain press). When it returns, the Space is told it was done. If
     * it throws, the Space is not told, and {@code onProblem} hears why. A connection is held open, so a
     * command arrives the moment it is sent; while it is away the Thing asks every two seconds. Needs the
     * Thing's own token. {@code stop()} on what it returns stops listening; so does {@code close()}.
     */
    public Listening onCommand(CommandHandler handler) {
        return onCommand(handler, Duration.ofSeconds(2), true);
    }

    /** The same, asking every {@code every} while the held connection is away; {@code hold} false only asks. */
    public Listening onCommand(CommandHandler handler, Duration every, boolean hold) {
        if (handler == null) throw new IllegalArgumentException("onCommand needs something to call.");
        if (asThing != null && !asThing.isEmpty()) throw new IllegalArgumentException(Core.NOT_THE_THINGS_TOKEN);
        Listening before;
        synchronized (lock) {
            if (closed) throw new ProblemException("This client is closed.");
            before = listening;
        }
        // One listener at a time: two would take each other's commands.
        if (before != null) before.stop();
        synchronized (lock) {
            if (commands == null) commands = new Core.Commands(http, address, token, timeout);
            listening = new Listening(this, commands, handler, Core.seconds(every), hold);
            return listening;
        }
    }

    /** How many messages wait to be delivered. */
    public int pending() {
        synchronized (lock) {
            return queue.size() + (sending != null ? 1 : 0);
        }
    }

    /** Wait until everything queued is delivered or given up on. */
    public void flush() {
        flush(null);
    }

    /** The same, for no longer than {@code atMost}. False when that was not enough. */
    public boolean flush(Duration atMost) {
        long end = atMost == null ? Long.MAX_VALUE : System.nanoTime() + atMost.toNanos();
        synchronized (lock) {
            while (!queue.isEmpty() || sending != null) {
                long left = atMost == null ? 60_000 : (end - System.nanoTime()) / 1_000_000;
                if (left <= 0) return false;
                try {
                    lock.wait(left);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            return true;
        }
    }

    /** Stop. Messages still waiting are refused: call {@code flush()} first to let them go. */
    @Override
    public void close() {
        List<Core.Item> waiting;
        Listening hearing;
        synchronized (lock) {
            closed = true;
            waiting = new ArrayList<>(queue);
            queue.clear();
            hearing = listening;
            lock.notifyAll();
        }
        for (Core.Item item : waiting) fail(item, new ProblemException("This client was closed before the message was sent."));
        if (hearing != null) hearing.stop();
        try {
            Runtime.getRuntime().removeShutdownHook(atExit);
        } catch (IllegalStateException ending) {
            // The program is already ending.
        }
    }

    private void fail(Core.Item item, ProblemException error) {
        item.future.completeExceptionally(error);
        tell(error);
    }

    void tell(ProblemException error) {
        if (onProblem == null) return;
        try {
            onProblem.accept(error);
        } catch (RuntimeException broken) {
            // A broken callback must not stop the queue or the listening.
        }
    }

    private void work() {
        double wait = retry;
        while (true) {
            Core.Item item;
            synchronized (lock) {
                if (closed || queue.isEmpty()) {
                    sending = null;
                    // Gone under the lock, so the next `send` starts another and no message is left behind.
                    if (worker == Thread.currentThread()) worker = null;
                    lock.notifyAll();
                    return;
                }
                item = sending = queue.removeFirst();
            }
            Core.Outcome result;
            boolean shut = false;
            while (true) {
                try {
                    result = Core.outcome(Core.post(http, url, token, item, timeout));
                } catch (IOException away) {
                    result = Core.AWAY;
                } catch (RuntimeException odd) {
                    result = new Core.Outcome(Core.Kind.FAIL, null, null, new ProblemException(String.valueOf(odd.getMessage())));
                }
                if (result.kind != Core.Kind.RETRY) break;
                // Sleep, but wake at once when the client is closed.
                long end = System.nanoTime() + Math.round(Core.pause(wait, result.after, maxRetry) * 1e9);
                synchronized (lock) {
                    while (!closed) {
                        long left = (end - System.nanoTime()) / 1_000_000;
                        if (left <= 0) break;
                        try {
                            lock.wait(left);
                        } catch (InterruptedException interrupted) {
                            closed = true;
                        }
                    }
                    shut = closed;
                }
                if (shut) break;
                wait = Math.min(maxRetry, wait * 2);
            }
            List<Core.Item> behind = new ArrayList<>();
            if (result.kind == Core.Kind.OK) {
                item.future.complete(result.answer);
                wait = retry;
            } else if (result.kind == Core.Kind.RETRY) {
                // Closed while waiting.
                fail(item, new ProblemException("This client was closed before the message was sent."));
            } else {
                fail(item, result.error);
                if (result.kind == Core.Kind.LIMIT) {
                    // At the limit: the ones behind it would be refused too. They are not even tried.
                    synchronized (lock) {
                        behind.addAll(queue);
                        queue.clear();
                    }
                }
            }
            for (Core.Item waiting : behind) fail(waiting, result.error);
            synchronized (lock) {
                sending = null;
                lock.notifyAll();
            }
        }
    }
}
