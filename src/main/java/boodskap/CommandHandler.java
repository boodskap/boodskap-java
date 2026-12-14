// SPDX-License-Identifier: Apache-2.0
package boodskap;

/** What does a command. When it returns, the Space is told it was done; when it throws, the Space is not told. */
@FunctionalInterface
public interface CommandHandler {
    void handle(Command command) throws Exception;
}
