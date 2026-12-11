
import java.util.*;

public final class KillingSquares {

    private KillingSquares() {}

    public record Toothpick(int row, int col) {
        @Override
        public String toString() {
            return "(" + row + "," + col + ")";
        }
    }

    // Stores the best path to a DP state.
    private static class Cell {
        int cost;
        Cell previous;
        Toothpick removed;

        Cell(int cost, Cell previous, Toothpick removed) {
            this.cost = cost;
            this.previous = previous;
            this.removed = removed;
        }
    }

    // Generate all toothpicks in row-major order.
    public static List<Toothpick> allToothpicks(int n) {
        List<Toothpick> sticks = new ArrayList<>();

        for (int r = 0; r <= 2 * n; r++) {
            for (int c = 0; c <= 2 * n; c++) {
                if ((r + c) % 2 == 1) {
                    sticks.add(new Toothpick(r, c));
                }
            }
        }

        return sticks;
    }

    // Get all toothpicks surrounding a square.
    public static List<Toothpick> perimeter(int i, int j, int k) {
        List<Toothpick> p = new ArrayList<>();

        for (int t = 0; t < k; t++) {
            p.add(new Toothpick(2 * i, 2 * j + 2 * t + 1));
            p.add(new Toothpick(2 * (i + k), 2 * j + 2 * t + 1));
            p.add(new Toothpick(2 * i + 2 * t + 1, 2 * j));
            p.add(new Toothpick(2 * i + 2 * t + 1, 2 * (j + k)));
        }

        return p;
    }

    // Find the minimum number of toothpicks to remove.
    public static List<Toothpick> breakAllSquares(int n) {

        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }

        if (n == 0) {
            return new ArrayList<>();
        }

        List<Toothpick> sticks = allToothpicks(n);
        int E = sticks.size();

        // Map each toothpick's coordinates to its processing index.
        int[][] index = new int[2 * n + 1][2 * n + 1];

        for (int[] row : index) {
            Arrays.fill(row, -1);
        }

        for (int e = 0; e < E; e++) {
            Toothpick t = sticks.get(e);
            index[t.row()][t.col()] = e;
        }

        // Enumerate all possible squares.
        List<int[]> squares = new ArrayList<>();

        for (int k = 1; k <= n; k++) {
            for (int i = 0; i + k <= n; i++) {
                for (int j = 0; j + k <= n; j++) {
                    squares.add(new int[]{i, j, k});
                }
            }
        }

        int S = squares.size();

        // For each toothpick, store the squares that:
        // contain it, start at it, or end at it.
        List<Integer>[] contains = new ArrayList[E];
        List<Integer>[] opens = new ArrayList[E];
        List<Integer>[] closes = new ArrayList[E];

        for (int e = 0; e < E; e++) {
            contains[e] = new ArrayList<>();
            opens[e] = new ArrayList<>();
            closes[e] = new ArrayList<>();
        }

        for (int s = 0; s < S; s++) {
            int[] square = squares.get(s);

            int first = Integer.MAX_VALUE;
            int last = -1;

            for (Toothpick t : perimeter(
                    square[0], square[1], square[2])) {

                int e = index[t.row()][t.col()];

                contains[e].add(s);
                first = Math.min(first, e);
                last = Math.max(last, e);
            }

            opens[first].add(s);
            closes[last].add(s);
        }

        /*
         * DP:
         * Key   = set of intact, unfinished squares.
         * Value = minimum removal cost to reach that state.
         *
         * BitSet is used as the state because it allows
         * efficient square insertion, removal and comparison.
         */
        Map<BitSet, Cell> current = new HashMap<>();

        BitSet empty = new BitSet(S);
        current.put(empty, new Cell(0, null, null));

        // Process every toothpick.
        for (int e = 0; e < E; e++) {

            Map<BitSet, Cell> next = new HashMap<>();

            for (Map.Entry<BitSet, Cell> entry : current.entrySet()) {

                BitSet state = entry.getKey();
                Cell cell = entry.getValue();

                // OPTION 1: REMOVE the current toothpick.
                // Every intact square containing it becomes broken.

                BitSet removeState = (BitSet) state.clone();

                for (int s : contains[e]) {
                    removeState.clear(s);
                }

                relax(next, removeState, cell.cost + 1,
                        cell, sticks.get(e));

                // OPTION 2: KEEP the current toothpick.
                // Squares starting here become intact and active.
                // Squares ending here must already be broken.

                BitSet keepState = (BitSet) state.clone();

                for (int s : opens[e]) {
                    keepState.set(s);
                }

                boolean valid = true;

                for (int s : closes[e]) {
                    if (keepState.get(s)) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    relax(next, keepState, cell.cost,
                            cell, null);
                }
            }

            current = next;
        }

        // All squares have finished processing.
        // Therefore, the final state must be empty.
        Cell best = current.get(empty);

        if (best == null) {
            throw new IllegalStateException("No valid solution found");
        }

        // Reconstruct the optimal solution.
        List<Toothpick> removed = new ArrayList<>();

        Cell cell = best;

        while (cell.previous != null) {
            if (cell.removed != null) {
                removed.add(cell.removed);
            }

            cell = cell.previous;
        }

        Collections.reverse(removed);

        return removed;
    }

    // Keep the cheapest path to each state.
    private static void relax(
            Map<BitSet, Cell> dp,
            BitSet state,
            int cost,
            Cell previous,
            Toothpick removed) {

        Cell existing = dp.get(state);

        if (existing == null || cost < existing.cost) {
            dp.put(state, new Cell(cost, previous, removed));
        }
    }

    // Check whether every square has at least one removed toothpick.
    public static boolean breaksAllSquares(
            int n, Collection<Toothpick> removed) {

        Set<Toothpick> rem = new HashSet<>(removed);

        for (int k = 1; k <= n; k++) {
            for (int i = 0; i + k <= n; i++) {
                for (int j = 0; j + k <= n; j++) {

                    boolean broken = false;

                    for (Toothpick t : perimeter(i, j, k)) {
                        if (rem.contains(t)) {
                            broken = true;
                            break;
                        }
                    }

                    if (!broken) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    // Display the board with removed toothpicks as spaces.
    public static String render(
            int n, Collection<Toothpick> removed) {

        Set<Toothpick> rem = new HashSet<>(removed);
        StringBuilder sb = new StringBuilder();

        for (int r = 0; r <= 2 * n; r++) {
            for (int c = 0; c <= 2 * n; c++) {

                if (r % 2 == 0 && c % 2 == 0) {
                    sb.append('+');
                }
                else if (r % 2 == 0) {
                    sb.append(
                            rem.contains(new Toothpick(r, c))
                                    ? "   " : "---");
                }
                else if (c % 2 == 0) {
                    sb.append(
                            rem.contains(new Toothpick(r, c))
                                    ? ' ' : '|');
                }
                else {
                    sb.append("   ");
                }
            }

            sb.append('\n');
        }

        return sb.toString();
    }
}
