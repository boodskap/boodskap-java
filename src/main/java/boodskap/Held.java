// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

/**
 * The held connection: a WebSocket to the Space, the JDK's own, kept by one thread.
 *
 * <p>While it is ready a command arrives the moment it is sent. While it is away the client asks instead,
 * so nothing depends on it.
 */
final class Held {
    /** Without a word for this long (the server pings every 30 seconds) the connection is taken for dead. */
    private static final double QUIET = 75.0;

    private final HttpClient http;
    private final String url;
    private final String token;
    private final double timeout;
    private final double first;
    private final double longest;
    private final Consumer<Map<String, Object>> onCommand;
    private final Runnable onChange;
    private final Object sleep = new Object();
    private final Thread thread;
    private volatile boolean ready;
    private volatile boolean stopping;
    private volatile Connection current;
    private volatile CountDownLatch bye;
    private double wait;

    Held(HttpClient http, String url, String token, double timeout, double first, double longest, Consumer<Map<String, Object>> onCommand, Runnable onChange) {
        this.http = http;
        this.url = url;
        this.token = token;
        this.timeout = timeout;
        this.first = first;
        this.longest = longest;
        this.onCommand = onCommand;
        this.onChange = onChange;
        this.thread = new Thread(this::run, "boodskap-held");
        this.thread.setDaemon(true);
        this.thread.start();
    }

    boolean ready() {
        return ready;
    }

    /** The server closes with 4000 + the HTTP status: these will never work, so do not come back. */
    private static boolean never(int code) {
        return code == 4401 || code == 4403 || code == 4404;
    }

    /** One connection, from its start to its end. */
    private final class Connection implements WebSocket.Listener {
        final CompletableFuture<Integer> ended = new CompletableFuture<>();
        volatile WebSocket socket;
        private final StringBuilder text = new StringBuilder();
        private volatile long heard = System.nanoTime();

        @Override
        public void onOpen(WebSocket webSocket) {
            webSocket.request(1);
        }

        @Override
        public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
            heard = System.nanoTime();
            text.append(data);
            if (last) {
                String whole = text.toString();
                text.setLength(0);
                try {
                    said(whole);
                } catch (RuntimeException broken) {
                    // One message that could not be read does not end the connection.
                }
            }
            webSocket.request(1);
            return null;
        }

        @Override
        public CompletionStage<?> onBinary(WebSocket webSocket, ByteBuffer data, boolean last) {
            heard = System.nanoTime();
            webSocket.request(1);
            return null;
        }

        @Override
        public CompletionStage<?> onPing(WebSocket webSocket, ByteBuffer message) {
            heard = System.nanoTime();
            webSocket.request(1);
            return null;
        }

        @Override
        public CompletionStage<?> onPong(WebSocket webSocket, ByteBuffer message) {
            heard = System.nanoTime();
            webSocket.request(1);
            return null;
        }

        @Override
        public CompletionStage<?> onClose(WebSocket webSocket, int statusCode, String reason) {
            ended.complete(statusCode);
            return null;
        }

        @Override
        public void onError(WebSocket webSocket, Throwable error) {
            ended.complete(1006);
        }

        private void said(String whole) {
            Object read;
            try {
                read = Json.read(whole);
            } catch (Json.Unreadable notJson) {
                return;
            }
            if (!(read instanceof Map)) return;
            @SuppressWarnings("unchecked")
            Map<String, Object> message = (Map<String, Object>) read;
            Object type = message.get("type");
            if ("ready".equals(type)) {
                ready = true;
                wait = first;
                onChange.run();
            } else if ("command".equals(type) && message.get("id") instanceof String) {
                onCommand.accept(message);
            } else if ("bye".equals(type)) {
                ended.complete(1000);
            }
        }

        /** Waits until the connection has ended, and gives the code it ended with. */
        int end() throws InterruptedException {
            while (true) {
                try {
                    return ended.get(1, TimeUnit.SECONDS);
                } catch (TimeoutException still) {
                    if (stopping && !ready) return 1000;
                    if ((System.nanoTime() - heard) / 1e9 > QUIET) return 1006;
                } catch (java.util.concurrent.ExecutionException impossible) {
                    return 1006;
                }
            }
        }

        void close() {
            WebSocket open = socket;
            if (open == null) return;
            try {
                if (!open.isOutputClosed()) open.sendClose(WebSocket.NORMAL_CLOSURE, "").get(500, TimeUnit.MILLISECONDS);
            } catch (Exception gone) {
                // Already gone.
            }
            open.abort();
        }
    }

    private void run() {
        wait = first;
        while (!stopping) {
            boolean never = false;
            Connection connection = new Connection();
            current = connection;
            try {
                CompletableFuture<WebSocket> opening = http.newWebSocketBuilder()
                    .header("Authorization", "Bearer " + token)
                    .header("User-Agent", Core.AGENT)
                    .connectTimeout(Core.seconds(timeout))
                    .buildAsync(URI.create(url), connection);
                try {
                    connection.socket = opening.get(Math.round(timeout * 1000) + 1000, TimeUnit.MILLISECONDS);
                } catch (TimeoutException slow) {
                    // Opened after all: not left behind.
                    opening.thenAccept(WebSocket::abort);
                    throw slow;
                }
                if (!stopping) never = never(connection.end());
            } catch (InterruptedException interrupted) {
                stopping = true;
            } catch (Exception away) {
                // Not taken, or the network is away: come back later.
            }
            boolean wasReady = ready;
            ready = false;
            current = null;
            connection.close();
            CountDownLatch said = bye;
            if (said != null) said.countDown();
            if (stopping || never) return;
            if (wasReady) onChange.run();
            synchronized (sleep) {
                if (!stopping) {
                    try {
                        sleep.wait(Math.max(1, Math.round(1000 * Math.min(longest, wait * (0.75 + ThreadLocalRandom.current().nextDouble() * 0.5)))));
                    } catch (InterruptedException interrupted) {
                        return;
                    }
                }
            }
            wait = Math.min(longest, wait * 2);
        }
    }

    /**
     * Say goodbye and wait for the answer: the Space hands this connection nothing after that, and every
     * command it did hand over has reached `onCommand` when this returns.
     */
    void stop() {
        stopping = true;
        Connection connection = current;
        WebSocket socket = connection == null ? null : connection.socket;
        if (socket != null && ready) {
            CountDownLatch said = new CountDownLatch(1);
            bye = said;
            try {
                socket.sendText("{\"type\":\"bye\"}", true).get(2, TimeUnit.SECONDS);
                said.await(2, TimeUnit.SECONDS);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            } catch (Exception gone) {
                // The connection went first: nothing is handed to it any more.
            }
        }
        connection = current;
        if (connection != null) connection.ended.complete(1000);
        synchronized (sleep) {
            sleep.notifyAll();
        }
        if (thread != Thread.currentThread()) {
            try {
                thread.join(Math.round(timeout * 1000) + 1000);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
