/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.algotask5;

/**
 *
 * @author PC
 */

import java.util.*;

public class KingArthurRoundTable {

    static final int MAX_N = 26;

    public static int[] seatKnights(int n, boolean[][] friends) {

        if (n <= 2 || n > MAX_N)
            throw new IllegalArgumentException("Invalid number of knights");

        if (friends == null || friends.length != n)
            throw new IllegalArgumentException("Invalid friendship matrix");

        for (boolean[] row : friends)
            if (row == null || row.length != n)
                throw new IllegalArgumentException("Invalid friendship matrix");

        int m = n - 1;

        int[] adj = new int[m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                if (i != j && friends[i + 1][j + 1]
                        && friends[j + 1][i + 1]) {
                    adj[i] |= 1 << j;
                }
            }
        }

        int[] dp = new int[1 << m];

        for (int i = 0; i < m; i++) {
            if (friends[0][i + 1] && friends[i + 1][0]) {
                dp[1 << i] = 1 << i;
            }
        }

        int full = (1 << m) - 1;

        for (int mask = 1; mask <= full; mask++) {

            int ends = dp[mask];

            if (ends == 0)
                continue;

            int reach = 0;

            for (int e = ends; e != 0; e &= e - 1) {
                int v = Integer.numberOfTrailingZeros(e);
                reach |= adj[v];
            }

            int next = reach & ~mask;

            for (int e = next; e != 0; e &= e - 1) {
                int u = Integer.numberOfTrailingZeros(e);
                dp[mask | (1 << u)] |= 1 << u;
            }
        }

        int last = -1;

        for (int e = dp[full]; e != 0; e &= e - 1) {

            int v = Integer.numberOfTrailingZeros(e);

            if (friends[v + 1][0] && friends[0][v + 1]) {
                last = v;
                break;
            }
        }

        if (last == -1)
            return null;

        int[] seating = new int[n];

        seating[0] = 0;

        int mask = full;
        int v = last;

        for (int pos = n - 1; pos >= 1; pos--) {

            seating[pos] = v + 1;

            int prevMask = mask ^ (1 << v);

            if (prevMask == 0)
                break;

            int prev = -1;

            for (int e = dp[prevMask]; e != 0; e &= e - 1) {

                int candidate = Integer.numberOfTrailingZeros(e);

                if ((adj[candidate] & (1 << v)) != 0) {
                    prev = candidate;
                    break;
                }
            }

            if (prev == -1)
                throw new IllegalStateException("Reconstruction failed");

            mask = prevMask;
            v = prev;
        }

        return seating;
    }

    public static boolean verify(int n, boolean[][] friends, int[] seating) {

        if (seating == null || seating.length != n)
            return false;

        boolean[] seen = new boolean[n];

        for (int x : seating) {

            if (x < 0 || x >= n || seen[x])
                return false;

            seen[x] = true;
        }

        for (int i = 0; i < n; i++) {

            int current = seating[i];
            int next = seating[(i + 1) % n];

            if (!friends[current][next] || !friends[next][current])
                return false;
        }

        return true;
    }
}
