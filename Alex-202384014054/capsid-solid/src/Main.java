// Alex 202384014054

import java.util.List;
import java.util.Set;

/**
 * Puts the pieces together and plays two capsids.
 *
 * This is the only class that uses "new" for the real shapes, capsids and
 * display. Everything else gets them from here (Dependency Inversion).
 */
public class Main {
    public static void main(String[] args) {
        IDisplay display = new TextDisplay();

        // Ring of 8, 2 resistant (2 and 5). The player knows the total, 2.
        //   0 shows 0: both neighbours, 1 and 7, are safe.
        //   1 shows 1: 0 is safe, so 2 is resistant.
        //   7 shows 0: 6 is safe.
        //   6 shows 1: 7 is safe, so 5 is resistant.
        //   Both resistant proteins are found, so 3 and 4 are safe.
        boolean ring = run(new RingShape(8), Set.of(2, 5), List.of(
                new DoseMove(0), new DoseMove(1), new FlagMove(2), new DoseMove(7),
                new DoseMove(6), new FlagMove(5), new DoseMove(3), new DoseMove(4)), display);

        // 3 x 3 grid, 1 resistant (4, in the middle). The same Game and Capsid
        // code works with a different shape.
        //   0 shows 0: its neighbours 1 and 3 are safe.
        //   1 shows 1: the resistant one is 2 or 4.
        //   3 shows 1: the resistant one is 4 or 6.
        //   There is only one, so it is 4, and all the others are safe.
        boolean grid = run(new GridShape(3, 3), Set.of(4), List.of(
                new DoseMove(0), new DoseMove(1), new DoseMove(3), new FlagMove(4), new DoseMove(2),
                new DoseMove(5), new DoseMove(6), new DoseMove(7), new DoseMove(8)), display);

        System.out.println(ring && grid ? "Both capsids cleared." : "Something went wrong.");
    }

    private static boolean run(ICapsidShape shape, Set<Integer> resistant, List<IMove> moves, IDisplay display) {
        List<String> problems = ShapeCheck.problems(shape);
        if (!problems.isEmpty()) {
            System.out.println(shape.name() + " breaks the ICapsidShape promises: " + problems);
            return false;
        }
        System.out.println("=== " + shape.name() + " (shape check passed) ===");
        Capsid capsid = new Capsid(shape, resistant);
        // The same object is passed twice, once as each small interface.
        boolean cleared = new Game(capsid, capsid, display).play(moves);
        System.out.println();
        return cleared;
    }
}
