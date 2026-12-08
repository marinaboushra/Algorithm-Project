/** Independent check of a solution. Not part of the algorithm itself. */
public class TilingVerifier {

    /** Returns null if the tiling is valid, otherwise a description of the first error. */
    public static String verify(int n, int missingRow, int missingCol, Tromino[] tiles) {
        int size = 1 << n;
        Tromino[][] board = new Tromino[size][size];

        for (Tromino t : tiles) {
            int minR = size, maxR = -1, minC = size, maxC = -1;
            for (int[] cell : t.cells) {
                int r = cell[0], c = cell[1];
                if (r < 0 || r >= size || c < 0 || c >= size) return "tile outside the board";
                if (r == missingRow && c == missingCol) return "tile covers the missing square";
                if (board[r][c] != null) return "two tiles overlap";
                board[r][c] = t;
                minR = Math.min(minR, r);
                maxR = Math.max(maxR, r);
                minC = Math.min(minC, c);
                maxC = Math.max(maxC, c);
            }
            // Three different cells inside a 2x2 box always form an L shape.
            if (maxR - minR != 1 || maxC - minC != 1) return "tile " + t.id + " is not L-shaped";
        }

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Tromino t = board[r][c];
                if (t == null) {
                    if (r != missingRow || c != missingCol) return "uncovered square";
                    continue;
                }
                if (clash(t, r + 1 < size ? board[r + 1][c] : null)
                        || clash(t, c + 1 < size ? board[r][c + 1] : null)) {
                    return "neighbouring tiles share a colour at (" + r + "," + c + ")";
                }
            }
        }
        return null;
    }

    private static boolean clash(Tromino a, Tromino b) {
        return b != null && a != b && a.color == b.color;
    }
}
