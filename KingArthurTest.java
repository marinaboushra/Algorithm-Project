
package com.mycompany.algorithmtask5;

import java.util.Arrays;

public class KingArthurTest {
    // Create a friendship matrix where everybody is friends
    static boolean[][] allFriends(int n) {
        boolean[][] f = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                f[i][j] = i != j;
            }
        }

        return f;
    }

    // Display one situation and its result
    static void showExample(String title, int n, boolean[][] friends) {
        System.out.println(title);
        System.out.println("Number of knights: " + n);

        try {
            int[] seating = KingArthur.seatKnights(n, friends);

            System.out.println("Result: SUCCESS");
            System.out.println("A valid circular seating is:");
            System.out.println(Arrays.toString(seating));
            System.out.println("Every neighboring pair is friends.");

        } catch (IllegalArgumentException e) {

            System.out.println("Result: REJECTED");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Situation 1: N = 1
        showExample(
            "Situation 1: Only one knight",
            1,
            new boolean[1][1]
        );

        // Situation 2: N = 2
        showExample(
            "Situation 2: Only two knights",
            2,
            new boolean[2][2]
        );

        // Situation 3: N = 3
        showExample(
            "Situation 3: Three knights (valid)",
            3,
            allFriends(3)
        );

        // Situation 4: Non-mutual friendship
        boolean[][] nonMutual = allFriends(4);
        nonMutual[0][1] = false;
        nonMutual[1][0] = true;

        showExample(
            "Situation 4: Non-mutual friendship",
            4,
            nonMutual
        );

        // Situation 5: A knight has fewer than half friends
        boolean[][] insufficient = new boolean[4][4];

        insufficient[0][1] = true;
        insufficient[1][0] = true;

        showExample(
            "Situation 5: Insufficient number of friends",
            4,
            insufficient
        );

        // Situation 6: Everybody is friends
        showExample(
            "Situation 6: All knights are friends",
            6,
            allFriends(6)
        );

        // Situation 7:six-knight example
        //Knights 0 and 1 are not friends with each other
        //Knights 2 and 3 are not friends with each other
        //Knights 4 and 5 are not friends with each other
        boolean[][] original = {
            {false, false, true, true, true, true},
            {false, false, true, true, true, true},
            {true, true, false, false, true, true},
            {true, true, false, false, true, true},
            {true, true, true, true, false, false},
            {true, true, true, true, false, false}
        };

        showExample(
            "Situation 7: six-knight example",
            6,
            original
        );
    }
}
