// Alex 202384014054

import java.util.ArrayList;
import java.util.List;

/**
 * Proteins in a flat grid, numbered row by row. Each one touches the
 * proteins above, below, left and right of it.
 *
 * Capsid and Game have no grid code: this class can be added or removed
 * without changing them. That is the Open/Closed principle in action.
 */
public class GridShape implements ICapsidShape {
    private final int columns;
    private final int rows;

    public GridShape(int columns, int rows) {
        if (columns < 1 || rows < 1) throw new IllegalArgumentException("a grid needs at least 1 row and 1 column");
        this.columns = columns;
        this.rows = rows;
    }

    @Override
    public String name() {
        return "Grid of " + columns + " x " + rows;
    }

    @Override
    public int size() {
        return columns * rows;
    }

    @Override
    public int[] neighbours(int protein) {
        int x = protein % columns;
        int y = protein / columns;
        List<Integer> found = new ArrayList<>();
        if (y > 0) found.add(protein - columns);
        if (y < rows - 1) found.add(protein + columns);
        if (x > 0) found.add(protein - 1);
        if (x < columns - 1) found.add(protein + 1);
        return found.stream().mapToInt(Integer::intValue).toArray();
    }
}
