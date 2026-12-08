
import java.util.*;

public class CoinRemoval {

    static class Result {
        boolean possible;
        int[] flips;

        Result(boolean possible, int[] flips) {
            this.possible = possible;
            this.flips = flips;
        }
    }

    public static Result removeCoins(int n, char[] coins) {

        char[] arr = coins.clone();
        boolean[] removed = new boolean[n];

        ArrayList<Integer> flips = new ArrayList<>();

        int remaining = n;

        while (remaining > 0) {

            int index = -1;

            // Find the leftmost Heads coin
            for (int i = 0; i < n; i++) {

                if (!removed[i] && arr[i] == 'H') {
                    index = i;
                    break;
                }
            }

            // No Heads coin available
            if (index == -1) {
                return new Result(false, new int[0]);
            }

            // Remove the selected coin
            removed[index] = true;
            flips.add(index);
            remaining--;

            // Flip original left neighbor if it exists
            if (index - 1 >= 0 && !removed[index - 1]) {
                arr[index - 1] =
                    (arr[index - 1] == 'H') ? 'T' : 'H';
            }

            // Flip original right neighbor if it exists
            if (index + 1 < n && !removed[index + 1]) {
                arr[index + 1] =
                    (arr[index + 1] == 'H') ? 'T' : 'H';
            }
        }

        // Convert ArrayList to int[]
        int[] result = flips.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        return new Result(true, result);
    }



    public static void main(String[] args) {
        char[] Test1 = {'H'}; // 1 head  -> possible
        char[] Test2 = {'T', 'H', 'T'}; // 1 head  -> possible
        char[] Test3 = {'H', 'T', 'H', 'T', 'H'}; // 3 heads -> possible
        char[] Test4 = {'T', 'T', 'H', 'H', 'T'}; // 2 heads -> impossible
        char[] Test5 = {'T', 'H', 'H', 'H', 'T'}; // 3 heads -> possible
        char[] Test6 = {'T', 'T', 'T', 'T'}; // 0 heads -> impossible
        char[] Test7 = {'H', 'H', 'T', 'H', 'T', 'H', 'T', 'H', 'H'}; // 6 heads -> impossible
        char[] Test8 = {'H', 'T', 'T', 'H', 'T', 'T', 'H', 'H', 'T'}; // 5 heads -> possible

        Result result = removeCoins(Test1.length, Test1);
        System.out.println("Test1 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));

        result = removeCoins(Test2.length, Test2);
        System.out.println("Test2 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));

        result = removeCoins(Test3.length, Test3);
        System.out.println("Test3 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));

        result = removeCoins(Test4.length, Test4);
        System.out.println("Test4 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));

        result = removeCoins(Test5.length, Test5);
        System.out.println("Test5 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));

        result = removeCoins(Test6.length, Test6);
        System.out.println("Test6 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));

        result = removeCoins(Test7.length, Test7);
        System.out.println("Test7 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));

        result = removeCoins(Test8.length, Test8);
        System.out.println("Test8 - Possible: " + result.possible + ", Sequence: " + Arrays.toString(result.flips));
        

        
    }
}

