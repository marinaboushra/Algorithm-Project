/** One L-shaped tile: three board cells and one colour. */
public class Tromino {

    public enum Color { RED, GREEN, BLUE }

    public final int id;          // order in which the tile was placed (1, 2, 3, ...)
    public final int[][] cells;   // 3 cells, each {row, col}, zero-based
    public final Color color;

    public Tromino(int id, int[][] cells, Color color) {
        this.id = id;
        this.cells = cells;
        this.color = color;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(String.format("#%-4d %-5s", id, color));
        for (int[] cell : cells) {
            sb.append(" (").append(cell[0]).append(',').append(cell[1]).append(')');
        }
        return sb.toString();
    }
}
