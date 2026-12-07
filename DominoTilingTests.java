public class DominoTilingTests {

    private static void printBoard(int n, int[] m1, int[] m2, DominoTiling.Result res) {
        String[][] grid = new String[n][n];
        grid[m1[0]][m1[1]] = " X";
        grid[m2[0]][m2[1]] = " X";
        int id = 1;
        for (int[] d : res.dominoes) {
            String label = String.format("%2d", id++);
            grid[d[0]][d[1]] = label;
            grid[d[2]][d[3]] = label;
        }
        for (int r = 0; r < n; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < n; c++) {
                sb.append(grid[r][c] == null ? " ." : grid[r][c]).append(' ');
            }
            System.out.println(sb);
        }
    }

    private static void runTest(String name, int n, int[] m1, int[] m2) {
        System.out.println("=== " + name + " ===");
        System.out.printf("Input: n=%d, missing1=(%d,%d), missing2=(%d,%d)%n",
                n, m1[0], m1[1], m2[0], m2[1]);
        long start = System.nanoTime();
        DominoTiling.Result res = DominoTiling.tileDominoes(n, m1, m2);
        long micros = (System.nanoTime() - start) / 1000;
        System.out.println("possible = " + res.possible + "  (" + micros + " us)");
        if (res.possible) {
            System.out.println("dominoes (" + res.dominoes.size() + "):");
            for (int[] d : res.dominoes) {
                System.out.printf("  (%d,%d)-(%d,%d)%n", d[0], d[1], d[2], d[3]);
            }
            printBoard(n, m1, m2, res);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        runTest("Test 1: 2x2, opposite colors missing", 2, new int[]{0, 0}, new int[]{0, 1});
        runTest("Test 2: 4x4, opposite colors missing", 4, new int[]{0, 0}, new int[]{3, 2});
        runTest("Test 3: 8x8, opposite colors missing", 8, new int[]{0, 0}, new int[]{7, 6});
        runTest("Test 4: 8x8, same color missing (impossible)", 8, new int[]{0, 0}, new int[]{7, 7});
        runTest("Test 5: 3x3, odd n (impossible)", 3, new int[]{0, 0}, new int[]{0, 1});
    }
}
