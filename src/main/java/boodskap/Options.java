// SPDX-License-Identifier: Apache-2.0
package boodskap;

import java.time.Duration;
import java.util.function.Consumer;

/**
 * What may be said beyond the Space address and the token:
 * {@code Boodskap.connect(address, token, new Options().queueSize(100).onProblem(System.err::println))}.
 */
public final class Options {
    String thing;
    int queueSize = 1000;
    Duration retry = Duration.ofSeconds(1);
    Duration maxRetry = Duration.ofSeconds(60);
    Duration timeout = Duration.ofSeconds(15);
    Consumer<ProblemException> onProblem;

    /** Send as this Thing. For API keys only: a Thing's own token already says which Thing it is. */
    public Options thing(String name) {
        this.thing = name;
        return this;
    }

    /** How many messages may wait (1,000). When more wait, the oldest is dropped. */
    public Options queueSize(int size) {
        this.queueSize = size;
        return this;
    }

    /** The first wait before a message is tried again (1 second). It doubles with every try. */
    public Options retry(Duration first) {
        this.retry = first;
        return this;
    }

    /** The longest wait between two tries (60 seconds). */
    public Options maxRetry(Duration longest) {
        this.maxRetry = longest;
        return this;
    }

    /** How long one try may take (15 seconds). */
    public Options timeout(Duration aTry) {
        this.timeout = aTry;
        return this;
    }

    /** Called for every message that was not delivered and every command that was not done. */
    public Options onProblem(Consumer<ProblemException> hears) {
        this.onProblem = hears;
        return this;
    }
}
