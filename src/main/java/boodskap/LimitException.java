// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.util.Map;

/** A limit of the plan is reached. Sending again does not help until it is raised or the period ends. */
public class LimitException extends ProblemException {
    private static final long serialVersionUID = 1L;

    public LimitException(Map<String, Object> problem) {
        super(problem.get("detail") instanceof String && !((String) problem.get("detail")).isEmpty()
            ? (String) problem.get("detail")
            : "The limit " + problem.get("meter") + " is reached.", 429, problem);
    }

    /** Which limit, for example messagesPerMonth. */
    @Override
    public String meter() {
        return super.meter();
    }

    /** How much is used, or null when the API did not say. */
    public Double used() {
        return number("used");
    }

    /** The limit, or null when the API did not say. */
    public Double limit() {
        return number("limit");
    }

    private Double number(String name) {
        Object value = problem().get(name);
        return value instanceof Number ? Double.valueOf(((Number) value).doubleValue()) : null;
    }
}
