// SPDX-License-Identifier: Apache-2.0
package boodskap;

/** What the Space asks the Thing to do: a name, and sometimes a value (null when it is a plain press). */
public final class Command {
    private final String id;
    private final String name;
    private final Object value;

    public Command(String id, String name, Object value) {
        this.id = id;
        this.name = name;
        this.value = value;
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }

    /** A Boolean, a Long, a Double, a String, or null for a plain press. */
    public Object value() {
        return value;
    }

    @Override
    public String toString() {
        return "Command(id=" + id + ", name=" + name + ", value=" + (value instanceof String ? Json.write(value) : String.valueOf(value)) + ")";
    }
}
