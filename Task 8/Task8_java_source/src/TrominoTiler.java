import java.util.ArrayList;
import java.util.List;

/**
 * Task 8 - Colored Tromino Tiling (Divide and Conquer).
 *
 * Colour rule:
 *   - a tile placed in a 2x2 block (base case): RED or GREEN, chequered by block position
 *   - a tile placed at the centre of a bigger board: BLUE
 */
public class TrominoTiler {

    public static final int MAX_N = 10;   // 1024 x 1024 board

    private final List<Tromino> tiles = new ArrayList<>();

    public static Tromino[] tileTromino(int n, int missingRow, int missingCol) {
        if (n < 2 || n > MAX_N) {
            throw new IllegalArgumentException("n must be between 2 and " + MAX_N);
        }
        int size = 1 << n;   // 2^n
        if (missingRow < 0 || missingRow >= size || missingCol < 0 || missingCol >= size) {
            throw new IllegalArgumentException("missing square must be inside 0.." + (size - 1));
        }
        TrominoTiler tiler = new TrominoTiler();
        tiler.solve(0, 0, size, missingRow, missingCol);
        return tiler.tiles.toArray(new Tromino[0]);
    }

    /**
     * Tiles the size x size board whose top-left cell is (top, left),
     * leaving only the cell (holeRow, holeCol) uncovered.
     */
    private void solve(int top, int left, int size, int holeRow, int holeCol) {
        // BASE CASE: 2x2 board, the three non-hole cells form one tromino.
        if (size == 2) {
            int[][] cells = new int[3][];
            int k = 0;
            for (int r = top; r < top + 2; r++) {
                for (int c = left; c < left + 2; c++) {
                    if (r != holeRow || c != holeCol) {
                        cells[k++] = new int[] {r, c};
                    }
                }
            }
            boolean even = (top / 2 + left / 2) % 2 == 0;
            place(cells, even ? Tromino.Color.RED : Tromino.Color.GREEN);
            return;
        }

        // DIVIDE: four quadrants, numbered 0=TL, 1=TR, 2=BL, 3=BR.
        int half = size / 2;
        int midRow = top + half;
        int midCol = left + half;
        int holeQuadrant = (holeRow < midRow ? 0 : 2) + (holeCol < midCol ? 0 : 1);

        // The four cells that touch the centre, one in each quadrant (same numbering).
        int[][] centre = {
            {midRow - 1, midCol - 1}, {midRow - 1, midCol},
            {midRow,     midCol - 1}, {midRow,     midCol}
        };

        // One tromino covers the centre cells of the three quadrants without the hole.
        int[][] cells = new int[3][];
        int k = 0;
        for (int q = 0; q < 4; q++) {
            if (q != holeQuadrant) {
                cells[k++] = centre[q];
            }
        }
        place(cells, Tromino.Color.BLUE);

        // CONQUER: every quadrant now has exactly one hole.
        for (int q = 0; q < 4; q++) {
            int qTop = (q < 2) ? top : midRow;
            int qLeft = (q % 2 == 0) ? left : midCol;
            if (q == holeQuadrant) {
                solve(qTop, qLeft, half, holeRow, holeCol);          // the real hole
            } else {
                solve(qTop, qLeft, half, centre[q][0], centre[q][1]); // the artificial hole
            }
        }
        // COMBINE: nothing to do, the quadrants never overlap.
    }

    private void place(int[][] cells, Tromino.Color color) {
        tiles.add(new Tromino(tiles.size() + 1, cells, color));
    }
}
