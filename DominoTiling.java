import java.util.ArrayList;
import java.util.List;

public class DominoTiling {

    /** Result of tileDominoes. Each domino is {row1, col1, row2, col2}. */
    public static class Result {
        public boolean possible;
        public List<int[]> dominoes = new ArrayList<>();
    }

    public static Result tileDominoes(int n, int[] missing1, int[] missing2) {
        if (n < 2 || n > 8) {
            throw new IllegalArgumentException("n must satisfy 2 <= n <= 8");
        }
        checkCell(n, missing1);
        checkCell(n, missing2);
        if (missing1[0] == missing2[0] && missing1[1] == missing2[1]) {
            throw new IllegalArgumentException("Missing squares must be different");
        }

        Result result = new Result();

        boolean oddBoard = (n * n - 2) % 2 != 0;
        boolean sameColor = (missing1[0] + missing1[1]) % 2 == (missing2[0] + missing2[1]) % 2;
        if (oddBoard || sameColor) {
            result.possible = false;
            return result;
        }

        boolean[][] filled = new boolean[n][n];
        filled[missing1[0]][missing1[1]] = true;
        filled[missing2[0]][missing2[1]] = true;

        result.possible = solve(n, filled, 0, result.dominoes);
        if (!result.possible) {
            result.dominoes.clear();
        }
        return result;
    }

    /** Backtracking: always cover the first empty square (row-major order). */
    private static boolean solve(int n, boolean[][] filled, int pos, List<int[]> placed) {
        while (pos < n * n && filled[pos / n][pos % n]) {
            pos++;
        }
        if (pos == n * n) {
            return true; // every square is covered
        }

        int r = pos / n;
        int c = pos % n;

        // Option 1: horizontal domino (with the square to the right)
        if (c + 1 < n && !filled[r][c + 1]) {
            filled[r][c] = filled[r][c + 1] = true;
            placed.add(new int[]{r, c, r, c + 1});
            if (solve(n, filled, pos + 1, placed)) {
                return true;
            }
            placed.remove(placed.size() - 1);
            filled[r][c] = filled[r][c + 1] = false;
        }

        // Option 2: vertical domino (with the square below)
        if (r + 1 < n && !filled[r + 1][c]) {
            filled[r][c] = filled[r + 1][c] = true;
            placed.add(new int[]{r, c, r + 1, c});
            if (solve(n, filled, pos + 1, placed)) {
                return true;
            }
            placed.remove(placed.size() - 1);
            filled[r][c] = filled[r + 1][c] = false;
        }

        return false; // dead end: caller will backtrack
    }

    private static void checkCell(int n, int[] cell) {
        if (cell == null || cell.length != 2
                || cell[0] < 0 || cell[0] >= n || cell[1] < 0 || cell[1] >= n) {
            throw new IllegalArgumentException("Missing square is outside the board");
        }
    }
}