// SPDX-License-Identifier: Apache-2.0
package boodskap.api;

import boodskap.Json;
import boodskap.LimitException;
import boodskap.ProblemException;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;

/**
 * How the generated {@link ApiClient} calls the API: one request, the answer as JSON, a problem as an
 * exception. Nothing is tried twice here; a write may carry an Idempotency-Key so you can try it again.
 */
public abstract class ApiCaller {
    private static final String AGENT = "boodskap-java/0.1.0";
    private final String api;
    private final String bearer;
    private final HttpClient http;
    private final Duration timeout;

    /**
     * @param apiAddress where the API is, for example the part of your Space address before {@code /v1}
     * @param bearer an API key, or a person's session token
     */
    protected ApiCaller(String apiAddress, String bearer) {
        this(apiAddress, bearer, Duration.ofSeconds(30));
    }

    protected ApiCaller(String apiAddress, String bearer, Duration timeout) {
        String address = apiAddress == null ? "" : apiAddress.trim();
        while (address.endsWith("/")) address = address.substring(0, address.length() - 1);
        if (!address.matches("^https?://[^/]+$")) throw new IllegalArgumentException("\"" + apiAddress + "\" is not the API's address. It looks like https://<api host>.");
        if (bearer == null || bearer.isEmpty()) throw new IllegalArgumentException("A key is needed: an API key of your Space.");
        this.api = address;
        this.bearer = bearer;
        this.timeout = timeout;
        this.http = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).connectTimeout(timeout).followRedirects(HttpClient.Redirect.NEVER).build();
    }

    private static String quote(String part) {
        return URLEncoder.encode(part, StandardCharsets.UTF_8).replace("+", "%20");
    }

    /**
     * One call. `path` has its {names} filled from `parts` in order; `headers` are name, value, name, value
     * (a null value is left out). The answer is what {@link Json#read} makes of it, null when it is empty,
     * and the text itself when it is not JSON.
     *
     * @throws LimitException at a limit of the plan (429 with a meter that is not "slow down")
     * @throws ProblemException for every other answer that is not a 2xx
     * @throws java.io.UncheckedIOException when the network is away
     */
    protected Object call(String method, String path, String[] parts, Map<String, ?> query, Object body, String... headers) {
        StringBuilder address = new StringBuilder(api);
        int part = 0;
        for (String piece : path.split("(?=\\{)|(?<=\\})")) {
            if (piece.startsWith("{")) {
                String value = parts[part++];
                if (value == null || value.isEmpty()) throw new IllegalArgumentException(piece + " is needed.");
                address.append(quote(value));
            } else {
                address.append(piece);
            }
        }
        if (query != null) {
            char join = '?';
            for (Map.Entry<String, ?> entry : query.entrySet()) {
                if (entry.getValue() == null) continue;
                address.append(join).append(quote(entry.getKey())).append('=').append(quote(String.valueOf(entry.getValue())));
                join = '&';
            }
        }
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(address.toString())).timeout(timeout)
            .header("Authorization", "Bearer " + bearer).header("User-Agent", AGENT).header("Accept", "application/json");
        for (int i = 0; i + 1 < headers.length; i += 2) {
            if (headers[i + 1] != null) request.header(headers[i], headers[i + 1]);
        }
        HttpRequest.BodyPublisher sent = HttpRequest.BodyPublishers.noBody();
        if (body instanceof CharSequence) {
            // Text is sent as it is (a CSV, a line of name=value); anything else as JSON.
            request.header("Content-Type", "text/plain");
            sent = HttpRequest.BodyPublishers.ofString(body.toString(), StandardCharsets.UTF_8);
        } else if (body != null) {
            request.header("Content-Type", "application/json");
            sent = HttpRequest.BodyPublishers.ofString(Json.write(body), StandardCharsets.UTF_8);
        }
        HttpResponse<String> response;
        try {
            response = http.send(request.method(method, sent).build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (IOException away) {
            throw new java.io.UncheckedIOException(away);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new java.io.UncheckedIOException(new IOException("Interrupted."));
        }
        int status = response.statusCode();
        String text = response.body() == null ? "" : response.body();
        if (status >= 200 && status < 300) {
            if (text.trim().isEmpty()) return null;
            try {
                return Json.read(text);
            } catch (Json.Unreadable notJson) {
                return text;
            }
        }
        Map<String, Object> problem = Json.readObject(text);
        Object meter = problem.get("meter");
        if (status == 429 && meter instanceof String && !((String) meter).isEmpty() && !"apiRequestsPerMinute".equals(meter)) throw new LimitException(problem);
        throw ProblemException.of(status, problem);
    }
}
