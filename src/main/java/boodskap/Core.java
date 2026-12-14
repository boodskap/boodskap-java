// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

/** One HTTP try, and what its answer means. Nothing here is for the person who uses the library. */
final class Core {
    private Core() {}

    /** The one 429 that means "slow down and try again" and not "a limit of your plan is reached". */
    static final String SLOW_DOWN = "apiRequestsPerMinute";
    static final String AGENT = "boodskap-java/0.1.0";
    /** The paths as the API documents them (the generated client holds the same words; a test compares). */
    static final String MESSAGES = "/v1/spaces/{key}/messages";
    static final String COMMANDS = "/v1/spaces/{key}/commands";
    static final String ACK = "/v1/spaces/{key}/commands/{command}/ack";
    static final String NOT_THE_THINGS_TOKEN = "onCommand needs the Thing's own token, not an API key with a Thing's name.";

    private static final Pattern SPACE = Pattern.compile("^https?://[^/]+/v1/spaces/[^/]+$");

    static String spaceUrl(String address) {
        String url = address == null ? "" : address.trim();
        while (url.endsWith("/")) url = url.substring(0, url.length() - 1);
        if (!SPACE.matcher(url).matches()) {
            throw new IllegalArgumentException("\"" + address + "\" is not a Space address. It looks like https://<api host>/v1/spaces/<space>; copy it from your Space.");
        }
        return url;
    }

    static String quote(String part) {
        return URLEncoder.encode(part, StandardCharsets.UTF_8).replace("+", "%20");
    }

    static String messagesUrl(String address, String thing) {
        return spaceUrl(address) + "/messages" + (thing != null && !thing.isEmpty() ? "?thing=" + quote(thing) : "");
    }

    static String checkToken(String token) {
        if (token == null || token.isEmpty()) throw new IllegalArgumentException("A token is needed: the Thing's token, from its page.");
        return token;
    }

    static HttpClient http(double timeout) {
        return HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).connectTimeout(seconds(timeout)).followRedirects(HttpClient.Redirect.NEVER).build();
    }

    static Duration seconds(double seconds) {
        return Duration.ofMillis(Math.max(1, Math.round(seconds * 1000)));
    }

    static double seconds(Duration time) {
        return time.toMillis() / 1000.0;
    }

    /** One message waiting to be sent. The key stays the same over every try, so it is never counted twice. */
    static final class Item {
        final byte[] body;
        final String contentType;
        /** Random, never a counter: a program starts again, and its counter with it. */
        final String key = UUID.randomUUID().toString();
        final CompletableFuture<Map<String, Object>> future = new CompletableFuture<>();

        Item(Object values) {
            String text;
            if (values instanceof CharSequence || values instanceof Number) {
                text = values instanceof Double || values instanceof Float ? Json.write(values) : values.toString();
                contentType = "text/plain";
            } else {
                text = Json.write(values);
                contentType = "application/json";
            }
            if (values == null || text.trim().isEmpty()) throw new ProblemException("There is nothing to send.");
            body = text.getBytes(StandardCharsets.UTF_8);
        }
    }

    /** One try. Throws IOException when the network is away. */
    static HttpResponse<String> post(HttpClient http, String url, String token, Item item, double timeout) throws IOException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
            .timeout(seconds(timeout))
            .header("Authorization", "Bearer " + token)
            .header("Content-Type", item.contentType)
            .header("Idempotency-Key", item.key)
            .header("User-Agent", AGENT)
            .POST(HttpRequest.BodyPublishers.ofByteArray(item.body))
            .build();
        return open(http, request);
    }

    static HttpResponse<String> open(HttpClient http, HttpRequest request) throws IOException {
        try {
            return http.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted.");
        }
    }

    enum Kind { OK, RETRY, LIMIT, FAIL }

    static final class Outcome {
        final Kind kind;
        /** OK: what the API made of the message. */
        final Map<String, Object> answer;
        /** RETRY: the seconds the server asked for, or null. */
        final Double after;
        /** LIMIT and FAIL: why. */
        final ProblemException error;

        Outcome(Kind kind, Map<String, Object> answer, Double after, ProblemException error) {
            this.kind = kind;
            this.answer = answer;
            this.after = after;
            this.error = error;
        }
    }

    static final Outcome AWAY = new Outcome(Kind.RETRY, null, null, null);

    static Outcome outcome(HttpResponse<String> response) {
        int status = response.statusCode();
        Map<String, Object> parsed = Json.readObject(response.body() == null || response.body().isEmpty() ? "{}" : response.body());
        if (status >= 200 && status < 300) return new Outcome(Kind.OK, parsed, null, null);
        boolean isProblem = response.headers().firstValue("content-type").orElse("").contains("application/problem+json");
        Map<String, Object> problem = isProblem ? parsed : null;
        Object meter = problem == null ? null : problem.get("meter");
        if (status == 429 && meter instanceof String && !((String) meter).isEmpty() && !SLOW_DOWN.equals(meter)) {
            return new Outcome(Kind.LIMIT, null, null, new LimitException(problem));
        }
        if (status == 408 || status == 429 || status >= 500) {
            Double after = null;
            try {
                double asked = Double.parseDouble(response.headers().firstValue("retry-after").orElse("").trim());
                if (asked > 0 && !Double.isInfinite(asked)) after = asked;
            } catch (NumberFormatException none) {
                // No number: the library's own wait.
            }
            return new Outcome(Kind.RETRY, null, after, null);
        }
        return new Outcome(Kind.FAIL, null, null, ProblemException.of(status, problem));
    }

    /** How long to wait before the next try: what the server asked, else `wait`, a little different each time. */
    static double pause(double wait, Double after, double longest) {
        return Math.min(longest, after != null ? after : wait * (0.75 + ThreadLocalRandom.current().nextDouble() * 0.5));
    }

    /** The network is away: ask again, less often, until it is back. */
    static double longer(double wait, double first, double longest) {
        return Math.min(longest, Math.max(wait, first) * 2);
    }

    static ProblemException notDone(Command command, Throwable why) {
        return new ProblemException("The command \"" + command.name() + "\" was not done: " + (why.getMessage() != null ? why.getMessage() : why.toString()));
    }

    /** What a client remembers while it listens, and the two things it asks of the API. Both calls block. */
    static final class Commands {
        private final HttpClient http;
        private final String url;
        private final String ack;
        private final double timeout;
        /** Where a connection is held for commands: the Space's address, as a WebSocket. */
        final String socketUrl;
        final String token;
        private String last;
        private final ArrayDeque<String> handled = new ArrayDeque<>();
        /** Done here, but the Space may not know yet: it is told again until it does. */
        private List<String> unanswered = new ArrayList<>();

        Commands(HttpClient http, String address, String token, double timeout) {
            String base = spaceUrl(address);
            int under = MESSAGES.length() - "/messages".length();
            this.http = http;
            this.url = base + COMMANDS.substring(under);
            this.ack = base + ACK.substring(under);
            this.timeout = timeout;
            this.socketUrl = "ws" + base.substring("http".length()) + "/socket";
            this.token = token;
        }

        private HttpRequest.Builder request(String address) {
            return HttpRequest.newBuilder(URI.create(address)).timeout(seconds(timeout)).header("Authorization", "Bearer " + token).header("User-Agent", AGENT);
        }

        /**
         * The commands that wait, oldest first. ProblemException: this will never work (a wrong token, no
         * such Space). IOException: worth asking again later.
         */
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> ask() throws IOException {
            HttpResponse<String> response = open(http, request(url + (last != null ? "?after=" + quote(last) : "")).GET().build());
            int status = response.statusCode();
            if (status == 401 || status == 403 || status == 404) throw outcome(response).error;
            if (status < 200 || status >= 300) throw new IOException("The API answered " + status + ".");
            Object rows;
            try {
                Object read = Json.read(response.body());
                if (!(read instanceof Map) || !((Map<String, Object>) read).containsKey("data")) throw new IOException("The answer could not be read.");
                rows = ((Map<String, Object>) read).get("data");
            } catch (Json.Unreadable unreadable) {
                throw new IOException("The answer could not be read.");
            }
            List<Map<String, Object>> found = new ArrayList<>();
            if (rows instanceof List) {
                for (Object row : (List<Object>) rows) {
                    if (row instanceof Map && ((Map<String, Object>) row).get("id") instanceof String) found.add((Map<String, Object>) row);
                }
            }
            return found;
        }

        /**
         * The command to do now, or null when it was already done here (the API hands one out again when it
         * did not hear the answer).
         */
        Command take(Map<String, Object> row) {
            String id = (String) row.get("id");
            last = id;
            if (handled.contains(id)) return null;
            handled.addLast(id);
            if (handled.size() > 500) handled.removeFirst();
            Object name = row.get("name");
            return new Command(id, name == null ? "" : String.valueOf(name), row.get("value"));
        }

        void done(Command command) {
            unanswered.add(command.id());
        }

        /** Tell the Space what was done. Gone or too late: nothing more to say. Anything else: say it again next round. */
        void answer() {
            List<String> waiting = unanswered;
            unanswered = new ArrayList<>();
            for (String done : waiting) {
                int status;
                try {
                    status = open(http, request(ack.replace("{command}", quote(done))).POST(HttpRequest.BodyPublishers.noBody()).build()).statusCode();
                } catch (IOException away) {
                    status = 0;
                }
                if (!((status >= 200 && status < 300) || status == 404 || status == 409)) unanswered.add(done);
            }
        }
    }
}
