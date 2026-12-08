import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Usage:
 *   java Main n row col          solve one case
 *   java Main --file tests.txt   solve every "n row col" line of a file
 *   java Main                    ask for the input
 */
public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        if (args.length == 3) {
            run(Integer.parseInt(args[0]), Integer.parseInt(args[1]), Integer.parseInt(args[2]));
        } else if (args.length == 2 && args[0].equals("--file")) {
            try (Scanner in = new Scanner(new File(args[1]))) {
                while (in.hasNextInt()) {
                    run(in.nextInt(), in.nextInt(), in.nextInt());
                }
            }
        } else {
            try (Scanner in = new Scanner(System.in)) {
                System.out.print("Enter n, missingRow, missingCol (zero-based): ");
                run(in.nextInt(), in.nextInt(), in.nextInt());
            }
        }
    }

    private static void run(int n, int row, int col) {
        System.out.println("=== n=" + n + ", missing=(" + row + "," + col + ") ===");
        Tromino[] tiles;
        try {
            tiles = TrominoTiler.tileTromino(n, row, col);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage() + "\n");
            return;
        }

        int size = 1 << n;
        System.out.println("Board " + size + "x" + size + ", " + tiles.length + " trominoes");
        for (Tromino t : tiles) {
            System.out.println(t);
        }
        if (size <= 32) {
            printBoard(size, tiles);
        }
        String error = TilingVerifier.verify(n, row, col, tiles);
        System.out.println("Verification: " + (error == null ? "PASSED" : "FAILED - " + error));
        System.out.println();
    }

    /** Each cell shows its colour letter and tile number; XX is the missing square. */
    private static void printBoard(int size, Tromino[] tiles) {
        String[][] board = new String[size][size];
        for (Tromino t : tiles) {
            for (int[] cell : t.cells) {
                board[cell[0]][cell[1]] = t.color.name().charAt(0) + String.valueOf(t.id);
            }
        }
        for (String[] line : board) {
            for (String s : line) {
                System.out.printf("%-5s", s == null ? "XX" : s);
            }
            System.out.println();
        }
    }
}
