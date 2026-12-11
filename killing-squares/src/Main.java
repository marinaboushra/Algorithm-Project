
import java.util.*;

public class Main {

    static int passed = 0;
    static int failed = 0;

    static void check(String name, boolean ok) {
        if (ok) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((ok ? "  [PASS] " : "  [FAIL] ") + name);
    }

    public static void main(String[] args) {

        if (args.length > 0) {
            for (String a : args) {
                demo(Integer.parseInt(a));
            }
            return;
        }

        System.out.println("################ TEST CASES ################");

        int[][] cases = {
                {1, 1},
                {2, 3},
                {3, 6},
                {4, 9},
                {5, 14}
        };

        for (int[] c : cases) {

            int n = c[0];
            int expected = c[1];

            System.out.println(
                    "\nTest: breakAllSquares(" + n +
                            ") expected size = " + expected);

            long start = System.nanoTime();

            List<KillingSquares.Toothpick> removed =
                    KillingSquares.breakAllSquares(n);

            double ms = (System.nanoTime() - start) / 1e6;

            System.out.println("  Removed: " + removed);
            System.out.printf("  Time: %.1f ms%n", ms);

            System.out.print(
                    indent(KillingSquares.render(n, removed)));

            check("size == " + expected,
                    removed.size() == expected);

            check("every square is broken",
                    KillingSquares.breaksAllSquares(n, removed));

        }

        // Edge cases.
        System.out.println("\nTest: edge cases");

        check("n = 0 -> empty list",
                KillingSquares.breakAllSquares(0).isEmpty());

        boolean threw = false;

        try {
            KillingSquares.breakAllSquares(-1);
        } catch (IllegalArgumentException e) {
            threw = true;
        }

        check("n = -1 -> IllegalArgumentException", threw);

        // Test the independent validity checker.
        System.out.println("\nTest: checker validation");

        check("rejects invalid n=2 solution",
                !KillingSquares.breaksAllSquares(2,
                        List.of(
                                new KillingSquares.Toothpick(1, 2),
                                new KillingSquares.Toothpick(3, 2)
                        )));

        // Summary.
        System.out.println("\n================ SUMMARY ================");
        System.out.println("Passed: " + passed +
                "   Failed: " + failed);

        if (failed > 0) {
            System.exit(1);
        }
    }


    // Solve and display one board.
    static void demo(int n) {

        long start = System.nanoTime();

        List<KillingSquares.Toothpick> removed =
                KillingSquares.breakAllSquares(n);

        System.out.println(
                "n=" + n +
                        " removed=" + removed.size() +
                        " of " + (2 * n * (n + 1)));

        System.out.println(removed);
        System.out.print(KillingSquares.render(n, removed));

        System.out.printf(
                "Time: %.1f ms%n",
                (System.nanoTime() - start) / 1e6);
    }

    static String indent(String s) {
        StringBuilder sb = new StringBuilder();

        for (String line : s.split("\n")) {
            sb.append("    ").append(line).append('\n');
        }

        return sb.toString();
    }
}
