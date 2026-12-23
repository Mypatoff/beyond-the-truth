package io.github.mypatoff.beyondthetruth.client;

/**
 * The client's copy of its player's kill count: the last thing the server said.
 * Nothing here decides anything. It uses no screen classes, so a server can load it safely.
 */
public final class ClientKillCount {
    private static int kills;
    private static boolean highlighted;

    private ClientKillCount() {
    }

    public static void set(int count, boolean highlight) {
        kills = count;
        highlighted = highlight;
    }

    static int get() {
        return kills;
    }

    static boolean highlighted() {
        return highlighted;
    }
}
