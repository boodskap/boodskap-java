// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The API did not take it and will not: what it answered, as RFC 9457 problem details. Also thrown for
 * what this library itself refuses (a closed client, a full queue); then {@link #status()} is 0.
 */
public class ProblemException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final int status;
    private final transient Map<String, Object> problem;

    public ProblemException(String message) {
        this(message, 0, null);
    }

    public ProblemException(String message, int status, Map<String, Object> problem) {
        super(message);
        this.status = status;
        this.problem = problem == null ? Collections.<String, Object>emptyMap() : Collections.unmodifiableMap(new LinkedHashMap<>(problem));
    }

    /** What the API answered when it was not a 2xx, read into the exception a person catches. */
    public static ProblemException of(int status, Map<String, Object> problem) {
        Map<String, Object> said = problem == null ? Collections.<String, Object>emptyMap() : problem;
        Object detail = said.get("detail");
        Object title = said.get("title");
        String message = detail instanceof String && !((String) detail).isEmpty() ? (String) detail
            : title instanceof String && !((String) title).isEmpty() ? (String) title
            : "The API answered " + status + ".";
        return new ProblemException(message, status, said);
    }

    /** The HTTP status, or 0 when the API was never asked. */
    public int status() {
        return status;
    }

    /** The problem's type, an address that names the kind of problem. Empty when the answer had none. */
    public String type() {
        return word("type");
    }

    public String title() {
        return word("title");
    }

    public String detail() {
        return word("detail");
    }

    /** On 429: which limit was reached. Empty otherwise. */
    public String meter() {
        return word("meter");
    }

    /** Everything the API said, by name. Empty when it said nothing readable. */
    public Map<String, Object> problem() {
        return problem == null ? Collections.<String, Object>emptyMap() : problem;
    }

    private String word(String name) {
        Object value = problem().get(name);
        return value instanceof String ? (String) value : "";
    }
}
