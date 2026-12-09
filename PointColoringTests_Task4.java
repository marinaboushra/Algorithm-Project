package com.mycompany.algorithm_task4;
import java.util.*;

public class Algorithm_Task4 {
static void runTest(String name, int[][] points, boolean s) {

        PointColoring.show = s;

        System.out.println("=== " + name + " ===");

        if (s) {
            System.out.println("Input : " + Arrays.deepToString(points));
        } else {
            System.out.println("n = " + points.length + " points");
        }

        char[] result = PointColoring.colorPoints(points.length, points);

        if (s) {
            System.out.println("Output: " + new String(result));
        }

        System.out.println("Valid : " + PointColoring.isValid(points, result));
        System.out.println();
    }

    public static void main(String[] args) {

        runTest("Test 1: 2x2 grid",
                new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 1}}, true);

        runTest("Test 2: one line, 5 points",
                new int[][]{{0, 0}, {1, 0}, {2, 0}, {3, 0}, {4, 0}}, true);

        runTest("Test 3: single point",
                new int[][]{{5, 5}}, true);

        runTest("Test 4: figure from the task",
                new int[][]{
                    {0, 0}, {1, 0}, {4, 0}, {6, 0},
                    {0, 1}, {2, 1}, {3, 1}, {5, 1},
                    {1, 2}, {3, 2}, {5, 2}, {6, 2},
                    {1, 3}, {2, 3}, {4, 3}, {6, 3}
                }, true);

        runTest("Test 5: empty",
                new int[][]{}, true);

        Random rnd = new Random(42);

        Set<Integer> seen = new HashSet<>();
        List<int[]> list = new ArrayList<>();

        while (list.size() < 1000) {
            int x = rnd.nextInt(10);
            int y = rnd.nextInt(200);

            if (seen.add(x * 1000 + y)) {
                list.add(new int[]{x, y});
            }
        }

        runTest("Test 6: 1000 random points",
                list.toArray(new int[0][]), true);
    }
}
