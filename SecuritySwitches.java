
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * Task 3 - Security Switches
 * Required Technique: Decrease and Conquer
 *
 * Assumptions:
 * 1. Switches are numbered from left to right.
 *    S1 is the leftmost switch and Sn is the rightmost switch.
 *
 * 2. All switches are initially ON.
 *
 * 3. The rightmost switch (Sn) can be toggled at any time.
 *
 * 4. Any other switch Si can be toggled only if:
 *    - Its immediate right neighbor (Si+1) is ON.
 *    - All switches to the right of Si+1 are OFF.
 *
 * 5. Only one switch can be toggled in each move.
 *
 * 6. The input n must be a positive integer.
 *
 * 7. The returned sequence uses 1-based switch numbering.
 */

public class SecuritySwitches {

    // Stores the minimum number of moves and toggle sequence
    public static class Result {

        int minMoves;
        List<Integer> toggles;

        public Result(List<Integer> toggles) {
            this.toggles = toggles;
            this.minMoves = toggles.size();
        }
    }

    // Main function
    public static Result turnOffSwitches(int n) {

        if (n < 1) {
            throw new IllegalArgumentException(
                "Number of switches must be at least 1."
            );
        }

        List<Integer> sequence = generateSequence(n);

        return new Result(sequence);
    }

    // Recursive function using Decrease and Conquer
    private static List<Integer> generateSequence(int n) {

        // Base Case
        if (n == 1) {
            List<Integer> base = new ArrayList<>();
            base.add(1);
            return base;
        }

        // Decrease: solve the problem for n-1 switches
        List<Integer> previous = generateSequence(n - 1);

        // Construct the solution for n switches
        List<Integer> current = new ArrayList<>();

        if (n % 2 == 0) {

            // Even n: add switch n after every previous move
            for (int move : previous) {
                current.add(move);
                current.add(n);
            }

        } else {

            // Odd n: add switch n before every previous move
            for (int move : previous) {
                current.add(n);
                current.add(move);
            }

            // Add one final toggle of switch n
            current.add(n);
        }

        return current;
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of switches: ");

        int n = input.nextInt();

        try {

            Result result = turnOffSwitches(n);

            System.out.println("\nNumber of switches: " + n);

            System.out.println(
                "Minimum number of moves: " + result.minMoves
            );

            System.out.println(
                "Toggle sequence: " + result.toggles
            );

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }

        input.close();
    }
}