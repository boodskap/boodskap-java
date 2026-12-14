// SPDX-License-Identifier: Apache-2.0
package boodskap;

/** Where it starts: {@code Boodskap.connect("YOUR_SPACE_ADDRESS", "YOUR_THING_TOKEN")}. */
public final class Boodskap {
    private Boodskap() {}

    /** A client from the Space address and a Thing token. Both are on the Thing's page, under "Show the code". */
    public static Client connect(String spaceAddress, String thingToken) {
        return new Client(spaceAddress, thingToken, new Options());
    }

    public static Client connect(String spaceAddress, String thingToken, Options options) {
        return new Client(spaceAddress, thingToken, options == null ? new Options() : options);
    }
}
