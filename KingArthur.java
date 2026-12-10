
package com.mycompany.algorithmtask5;

public class KingArthur {

    static final int MAX_N = 22;

    /**
     * Returns a valid circular seating of knights.
     * Returns null if no seating exists.
     */
    public static int[] seatKnights(int n, boolean[][] friends) {

        if (n <= 2) {
            throw new IllegalArgumentException(
                "Number of knights must be greater than 2"
            );
        }

        if (n > MAX_N) {
            throw new IllegalArgumentException(
                "Number of knights must not exceed " + MAX_N
            );
        }

        validate(n, friends);

        int full = (1 << n) - 1;

        // DP array: dp[mask] stores possible ending knights
        int[] dp = new int[1 << n];

        // Base case: Start with knight 0
        dp[1] = 1;

        // Build adjacency bitmasks
        int[] adj = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i != j && friends[i][j]) {
                    adj[i] |= 1 << j;
                }
            }
        }

        // Dynamic Programming
        for (int mask = 1; mask <= full; mask += 2) {

            int ends = dp[mask];

            if (ends == 0) {
                continue;
            }

            for (int v = 0; v < n; v++) {

                if ((ends & (1 << v)) == 0) {
                    continue;
                }

                // Find unvisited friends
                int cand = adj[v] & ~mask;

                while (cand != 0) {

                    int u = Integer.numberOfTrailingZeros(cand);

                    cand &= cand - 1;

                    dp[mask | (1 << u)] |= 1 << u;
                }
            }
        }

        // Find a final knight who is friends with knight 0
        int last = -1;

        for (int v = 1; v < n; v++) {

            if ((dp[full] & (1 << v)) != 0
                    && friends[v][0]) {

                last = v;
                break;
            }
        }

        // No Hamiltonian cycle found
        if (last == -1) {
            return null;
        }

        // Reconstruct the seating backwards
        int[] seating = new int[n];

        int mask = full;
        int cur = last;

        for (int pos = n - 1; pos >= 1; pos--) {

            seating[pos] = cur;

            int prevMask = mask ^ (1 << cur);

            int prev = -1;

            for (int u = 0; u < n; u++) {

                if ((dp[prevMask] & (1 << u)) != 0
                        && friends[u][cur]) {

                    prev = u;
                    break;
                }
            }

            mask = prevMask;
            cur = prev;
        }

        seating[0] = 0;

        return seating;
    }

    /**
     * Checks the input conditions.
     */
    static void validate(int n, boolean[][] f) {

        if (f == null) {
            throw new IllegalArgumentException(
                "Friendship matrix cannot be null"
            );
        }

        if (f.length != n) {
            throw new IllegalArgumentException(
                "Incorrect friendship matrix dimensions"
            );
        }

        for (int i = 0; i < n; i++) {

            if (f[i] == null || f[i].length != n) {
                throw new IllegalArgumentException(
                    "Incorrect friendship matrix dimensions"
                );
            }

            int deg = 0;

            for (int j = 0; j < n; j++) {

                // Friendship must be mutual
                if (i != j && f[i][j] != f[j][i]) {
                    throw new IllegalArgumentException(
                        "Friendship must be mutual: " + i + "," + j
                    );
                }

                // Count friends
                if (i != j && f[i][j]) {
                    deg++;
                }
            }

            // Each knight must have at least half of all knights as friends
            if (2 * deg < n) {
                throw new IllegalArgumentException(
                    "Knight " + i +
                    " has fewer than n/2 friends"
                );
            }
        }
    }

    /**
     * Checks whether the returned seating is valid.
     */
    public static boolean isValid(int n, boolean[][] f, int[] s) {

        if (s == null || s.length != n || f == null || f.length != n) {
            return false;
        }

        boolean[] seen = new boolean[n];

        for (int k : s) {

            if (k < 0 || k >= n || seen[k]) {
                return false;
            }

            seen[k] = true;
        }

        for (int i = 0; i < n; i++) {

            int current = s[i];
            int next = s[(i + 1) % n];

            if (f[current] == null || f[current].length != n) {
                return false;
            }

            if (!f[current][next]) {
                return false;
            }
        }

        return true;
    }
}
