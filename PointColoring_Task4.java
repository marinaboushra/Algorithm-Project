
package com.mycompany.algorithm_task4;

import java.util.*;

public class PointColoring {

    static boolean show = false;

    public static Map<Integer, List<Integer>> groupByX(int[][] points) {
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < points.length; i++) {
            groups.putIfAbsent(points[i][0], new ArrayList<>());
            groups.get(points[i][0]).add(i);
        }
        return groups;
    }

    public static Map<Integer, List<Integer>> groupByY(int[][] points) {
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < points.length; i++) {
            groups.putIfAbsent(points[i][1], new ArrayList<>());
            groups.get(points[i][1]).add(i);
        }
        return groups;
    }

    public static char[] initialColoring(int n) {
        char[] color = new char[n];
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                color[i] = 'B';
            } else {
                color[i] = 'W';
            }
        }
        return color;
    }

    public static Map<Integer, Integer> computeBalance(
            Map<Integer, List<Integer>> groups, char[] color) {

        Map<Integer, Integer> balance = new HashMap<>();

        for (Map.Entry<Integer, List<Integer>> entry : groups.entrySet()) {
            int b = 0;

            for (int i : entry.getValue()) {
                if (color[i] == 'B') {
                    b++;
                } else {
                    b--;
                }
            }

            balance.put(entry.getKey(), b);
        }

        return balance;
    }

    public static int[] findBadLine(
            Map<Integer, Integer> balX,
            Map<Integer, Integer> balY) {

        for (Map.Entry<Integer, Integer> entry : balX.entrySet()) {
            if (Math.abs(entry.getValue()) >= 2) {
                return new int[]{0, entry.getKey()};
            }
        }

        for (Map.Entry<Integer, Integer> entry : balY.entrySet()) {
            if (Math.abs(entry.getValue()) >= 2) {
                return new int[]{1, entry.getKey()};
            }
        }

        return null;
    }

    public static boolean repairOnce(
            int[][] points,
            char[] color,
            Map<Integer, List<Integer>> groupsX,
            Map<Integer, List<Integer>> groupsY,
            Map<Integer, Integer> balX,
            Map<Integer, Integer> balY) {

        int[] bad = findBadLine(balX, balY);

        if (bad == null) {
            return false;
        }

        int type = bad[0];
        int coord = bad[1];

        int startBalance;
        if (type == 0) {
            startBalance = balX.get(coord);
        } else {
            startBalance = balY.get(coord);
        }

        char wanted;
        if (startBalance > 0) {
            wanted = 'B';
        } else {
            wanted = 'W';
        }

        if (show) {
            System.out.println("Repair started on "
                    + (type == 0 ? "vertical line x=" : "horizontal line y=")
                    + coord + " (surplus color " + wanted + ")");
        }

        boolean[] visited = new boolean[points.length];

        while (true) {
            List<Integer> group;

            if (type == 0) {
                group = groupsX.get(coord);
            } else {
                group = groupsY.get(coord);
            }

            int chosen = -1;

            for (int p : group) {
                if (!visited[p] && color[p] == wanted) {
                    chosen = p;
                    break;
                }
            }

            if (chosen == -1) {
                break;
            }

            visited[chosen] = true;

            int delta;
            if (color[chosen] == 'B') {
                color[chosen] = 'W';
                delta = -2;
            } else {
                color[chosen] = 'B';
                delta = 2;
            }

            int x = points[chosen][0];
            int y = points[chosen][1];

            balX.put(x, balX.get(x) + delta);
            balY.put(y, balY.get(y) + delta);

            if (show) {
                System.out.println("  flip point " + chosen
                        + " (" + x + "," + y + ") -> " + color[chosen]);
            }

            if (type == 0) {
                type = 1;
                coord = y;
            } else {
                type = 0;
                coord = x;
            }

            if (wanted == 'B') {
                wanted = 'W';
            } else {
                wanted = 'B';
            }
        }

        return true;
    }

    public static char[] colorPoints(int n, int[][] points) {

        Map<Integer, List<Integer>> groupsX = groupByX(points);
        Map<Integer, List<Integer>> groupsY = groupByY(points);

        char[] color = initialColoring(n);

        Map<Integer, Integer> balX = computeBalance(groupsX, color);
        Map<Integer, Integer> balY = computeBalance(groupsY, color);

        while (repairOnce(points, color, groupsX, groupsY, balX, balY)) {
        }

        return color;
    }

    public static boolean isValidColoring(
            Map<Integer, List<Integer>> groups, char[] colors) {

        for (List<Integer> group : groups.values()) {
            int black = 0;
            int white = 0;

            for (int index : group) {
                if (colors[index] == 'B') {
                    black++;
                } else {
                    white++;
                }
            }

            if (Math.abs(black - white) > 1) {
                return false;
            }
        }

        return true;
    }

    public static boolean isValid(int[][] points, char[] colors) {
        return isValidColoring(groupByX(points), colors)
                && isValidColoring(groupByY(points), colors);
    }
}
