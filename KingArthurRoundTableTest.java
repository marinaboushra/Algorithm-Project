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

public class KingArthurRoundTableTest {

    static boolean[][] fromEnemies(int n, int[][] enemies) {

        boolean[][] friends = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                friends[i][j] = i != j;
            }
        }

        for (int[] e : enemies) {
            friends[e[0]][e[1]] = false;
            friends[e[1]][e[0]] = false;
        }

        return friends;
    }

    static boolean minDegreeOK(int n, boolean[][] friends) {

        for (int i = 0; i < n; i++) {

            int degree = 0;

            for (int j = 0; j < n; j++) {
                if (friends[i][j])
                    degree++;
            }

            if (2 * degree < n)
                return false;
        }

        return true;
    }

    static void runTest(String name, int n, boolean[][] friends) {

        System.out.println( name);

        int[] seating = KingArthurRoundTable.seatKnights(n, friends);

        System.out.println("Seating: " + Arrays.toString(seating));

        System.out.println(
            "Valid: " +
            KingArthurRoundTable.verify(n, friends, seating)
        );

        System.out.println();
    }

    public static void main(String[] args) {

        // Test 1: Three knights, everyone is friends

        runTest(
            "Test 1: All friends",
            3,
            fromEnemies(3, new int[][]{})
        );

        // Test 2: K3,3 graph

        int n2 = 6;
        boolean[][] k33 = new boolean[n2][n2];

        for (int i = 0; i < 3; i++) {
            for (int j = 3; j < 6; j++) {
                k33[i][j] = true;
                k33[j][i] = true;
            }
        }

        runTest("Test 2: K3,3", n2, k33);

        // Test 3: Ring of enemies

        int n3 = 8;
        int[][] enemies = new int[n3][2];

        for (int i = 0; i < n3; i++) {
            enemies[i][0] = i;
            enemies[i][1] = (i + 1) % n3;
        }

        runTest(
            "Test 3: Ring of enemies",
            n3,
            fromEnemies(n3, enemies)
        );

        // Test 4: Random graph with minimum degree >= n/2

        int n4 = 16;
        boolean[][] randomGraph = new boolean[n4][n4];

        Random random = new Random(7);

        do {
            for (int i = 0; i < n4; i++) {
                Arrays.fill(randomGraph[i], false);
            }

            for (int i = 0; i < n4; i++) {
                for (int j = i + 1; j < n4; j++) {

                    boolean friend = random.nextDouble() < 0.55;

                    randomGraph[i][j] = friend;
                    randomGraph[j][i] = friend;
                }
            }

        } while (!minDegreeOK(n4, randomGraph));

        runTest("Test 4: Random graph", n4, randomGraph);

        // Test 5: Twenty knights, everyone is friends

        runTest(
            "Test 5: Stress test",
            20,
            fromEnemies(20, new int[][]{})
        );
    }
}

