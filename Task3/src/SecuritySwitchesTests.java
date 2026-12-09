public class SecuritySwitchesTests {

    public static void main(String[] args) {

        int[] testCases = {1, 2, 3, 4, 5};

        for (int n : testCases) {

            System.out.println("--------------------------------");
            System.out.println("Test Case: " + n + " switches");

            SecuritySwitches.Result result =
                SecuritySwitches.turnOffSwitches(n);

            System.out.println(
                "Minimum number of moves: " + result.minMoves
            );

            System.out.println(
                "Toggle sequence: " + result.toggles
            );

            System.out.println();
        }
    }
}
