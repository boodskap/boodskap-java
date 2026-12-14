// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * JSON, read and written by hand: the JDK has none and this library takes no other.
 *
 * <p>An object is a {@code Map<String, Object>} (in the order it was written), an array a
 * {@code List<Object>}, a string a {@code String}, a whole number a {@code Long}, any other number a
 * {@code Double}, then {@code Boolean} and {@code null}.
 */
public final class Json {
    private Json() {}

    /** Text that is not JSON. */
    public static final class Unreadable extends IllegalArgumentException {
        private static final long serialVersionUID = 1L;

        Unreadable(String message) {
            super(message);
        }
    }

    // ---------- Writing ----------

    /** The value as JSON text. Maps, Iterables, arrays of Object, Strings, Numbers, Booleans and null. */
    public static String write(Object value) {
        StringBuilder out = new StringBuilder();
        write(value, out, 0);
        return out.toString();
    }

    private static void write(Object value, StringBuilder out, int depth) {
        if (depth > 200) throw new IllegalArgumentException("Too deep to write as JSON.");
        if (value == null) {
            out.append("null");
        } else if (value instanceof String || value instanceof Character || value instanceof Enum) {
            text(value.toString(), out);
        } else if (value instanceof Boolean) {
            out.append(value.toString());
        } else if (value instanceof Double || value instanceof Float) {
            double number = ((Number) value).doubleValue();
            if (Double.isNaN(number) || Double.isInfinite(number)) throw new IllegalArgumentException("JSON has no word for " + number + ".");
            // 21.0 is written as 21, the way every other library of ours writes it.
            if (number == Math.rint(number) && Math.abs(number) < 1e15) out.append((long) number);
            else out.append(value instanceof Float ? Float.toString((Float) value) : Double.toString(number));
        } else if (value instanceof Number) {
            out.append(value.toString());
        } else if (value instanceof Map) {
            out.append('{');
            boolean first = true;
            for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
                if (!first) out.append(',');
                first = false;
                text(String.valueOf(entry.getKey()), out);
                out.append(':');
                write(entry.getValue(), out, depth + 1);
            }
            out.append('}');
        } else if (value instanceof Iterable) {
            out.append('[');
            boolean first = true;
            for (Object item : (Iterable<?>) value) {
                if (!first) out.append(',');
                first = false;
                write(item, out, depth + 1);
            }
            out.append(']');
        } else if (value instanceof Object[]) {
            write(java.util.Arrays.asList((Object[]) value), out, depth);
        } else {
            throw new IllegalArgumentException("A " + value.getClass().getName() + " cannot be written as JSON.");
        }
    }

    private static void text(String text, StringBuilder out) {
        out.append('"');
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            switch (c) {
                case '"': out.append("\\\""); break;
                case '\\': out.append("\\\\"); break;
                case '\n': out.append("\\n"); break;
                case '\r': out.append("\\r"); break;
                case '\t': out.append("\\t"); break;
                case '\b': out.append("\\b"); break;
                case '\f': out.append("\\f"); break;
                default:
                    // Control characters, and half of a pair that has lost its other half.
                    boolean lone = Character.isSurrogate(c)
                        && !(Character.isHighSurrogate(c) && i + 1 < text.length() && Character.isLowSurrogate(text.charAt(i + 1)))
                        && !(Character.isLowSurrogate(c) && i > 0 && Character.isHighSurrogate(text.charAt(i - 1)));
                    if (c < 0x20 || lone) out.append(String.format("\\u%04x", (int) c));
                    else out.append(c);
            }
        }
        out.append('"');
    }

    // ---------- Reading ----------

    /** The value the text says. Throws {@link Unreadable} when it is not JSON. */
    public static Object read(String text) {
        if (text == null) throw new Unreadable("There is no text to read.");
        Reader reader = new Reader(text);
        reader.space();
        Object value = reader.value(0);
        reader.space();
        if (reader.at < text.length()) throw reader.wrong("something after the end");
        return value;
    }

    /** The object the text says, or an empty one when it says something else or nothing readable. */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> readObject(String text) {
        try {
            Object value = read(text);
            if (value instanceof Map) return (Map<String, Object>) value;
        } catch (Unreadable notJson) {
            // An answer that is not JSON says nothing.
        }
        return new LinkedHashMap<>();
    }

    private static final class Reader {
        private final String text;
        private int at;

        Reader(String text) {
            this.text = text;
        }

        Unreadable wrong(String what) {
            return new Unreadable("Not JSON: " + what + " at character " + at + ".");
        }

        void space() {
            while (at < text.length()) {
                char c = text.charAt(at);
                if (c != ' ' && c != '\n' && c != '\r' && c != '\t') break;
                at++;
            }
        }

        Object value(int depth) {
            if (depth > 200) throw wrong("too deep");
            if (at >= text.length()) throw wrong("the text ends early");
            char c = text.charAt(at);
            if (c == '{') return object(depth);
            if (c == '[') return array(depth);
            if (c == '"') return string();
            if (c == 't') return word("true", Boolean.TRUE);
            if (c == 'f') return word("false", Boolean.FALSE);
            if (c == 'n') return word("null", null);
            if (c == '-' || (c >= '0' && c <= '9')) return number();
            throw wrong("an unexpected '" + c + "'");
        }

        Object word(String word, Object means) {
            if (!text.startsWith(word, at)) throw wrong("an unknown word");
            at += word.length();
            return means;
        }

        Map<String, Object> object(int depth) {
            Map<String, Object> map = new LinkedHashMap<>();
            at++;
            space();
            if (at < text.length() && text.charAt(at) == '}') {
                at++;
                return map;
            }
            while (true) {
                space();
                if (at >= text.length() || text.charAt(at) != '"') throw wrong("a name was expected");
                String name = string();
                space();
                if (at >= text.length() || text.charAt(at) != ':') throw wrong("a ':' was expected");
                at++;
                space();
                map.put(name, value(depth + 1));
                space();
                if (at >= text.length()) throw wrong("the text ends early");
                char c = text.charAt(at++);
                if (c == '}') return map;
                if (c != ',') {
                    at--;
                    throw wrong("a ',' or '}' was expected");
                }
            }
        }

        List<Object> array(int depth) {
            List<Object> list = new ArrayList<>();
            at++;
            space();
            if (at < text.length() && text.charAt(at) == ']') {
                at++;
                return list;
            }
            while (true) {
                space();
                list.add(value(depth + 1));
                space();
                if (at >= text.length()) throw wrong("the text ends early");
                char c = text.charAt(at++);
                if (c == ']') return list;
                if (c != ',') {
                    at--;
                    throw wrong("a ',' or ']' was expected");
                }
            }
        }

        String string() {
            StringBuilder out = new StringBuilder();
            at++;
            while (true) {
                if (at >= text.length()) throw wrong("a string does not end");
                char c = text.charAt(at++);
                if (c == '"') return out.toString();
                if (c < 0x20) {
                    at--;
                    throw wrong("a control character in a string");
                }
                if (c != '\\') {
                    out.append(c);
                    continue;
                }
                if (at >= text.length()) throw wrong("a string does not end");
                char escaped = text.charAt(at++);
                switch (escaped) {
                    case '"': out.append('"'); break;
                    case '\\': out.append('\\'); break;
                    case '/': out.append('/'); break;
                    case 'n': out.append('\n'); break;
                    case 'r': out.append('\r'); break;
                    case 't': out.append('\t'); break;
                    case 'b': out.append('\b'); break;
                    case 'f': out.append('\f'); break;
                    case 'u':
                        if (at + 4 > text.length()) throw wrong("a \\u that is too short");
                        int code = 0;
                        for (int i = 0; i < 4; i++) {
                            int digit = Character.digit(text.charAt(at + i), 16);
                            if (digit < 0) throw wrong("a \\u that is not four hex digits");
                            code = code * 16 + digit;
                        }
                        at += 4;
                        out.append((char) code);
                        break;
                    default:
                        at--;
                        throw wrong("an unknown escape");
                }
            }
        }

        Object number() {
            int start = at;
            if (text.charAt(at) == '-') at++;
            int digits = digits();
            if (digits == 0) throw wrong("a number without digits");
            if (digits > 1 && text.charAt(at - digits) == '0') {
                at -= digits;
                throw wrong("a number that starts with 0");
            }
            boolean whole = true;
            if (at < text.length() && text.charAt(at) == '.') {
                whole = false;
                at++;
                if (digits() == 0) throw wrong("a number that ends in '.'");
            }
            if (at < text.length() && (text.charAt(at) == 'e' || text.charAt(at) == 'E')) {
                whole = false;
                at++;
                if (at < text.length() && (text.charAt(at) == '+' || text.charAt(at) == '-')) at++;
                if (digits() == 0) throw wrong("a number with an empty exponent");
            }
            String written = text.substring(start, at);
            if (whole) {
                try {
                    return Long.valueOf(written);
                } catch (NumberFormatException tooLong) {
                    // Larger than a long holds: kept as near as a double can.
                }
            }
            return Double.valueOf(written);
        }

        int digits() {
            int start = at;
            while (at < text.length() && text.charAt(at) >= '0' && text.charAt(at) <= '9') at++;
            return at - start;
        }
    }
}
