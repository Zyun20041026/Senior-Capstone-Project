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

        // Ring of 8 proteins, resistant ones at 2 and 5.
        // Reasoning: protein 0 shows 0, so 1 and 7 are safe. Protein 1 shows 1
        // and 0 is safe, so 2 is resistant. Protein 7 shows 0, so 6 is safe.
        // Protein 6 shows 1 and 7 is safe, so 5 is resistant.
        boolean ring = run(new RingShape(8), Set.of(2, 5), List.of(
                Move.dose(0), Move.dose(1), Move.flag(2), Move.dose(7),
                Move.dose(6), Move.flag(5), Move.dose(3), Move.dose(4)), display);

        // 3 x 3 grid, resistant one in the middle (4).
        // The same Game and Capsid code works with a different shape.
        boolean grid = run(new GridShape(3, 3), Set.of(4), List.of(
                Move.dose(0), Move.dose(1), Move.dose(2), Move.dose(3), Move.flag(4),
                Move.dose(5), Move.dose(6), Move.dose(7), Move.dose(8)), display);

        System.out.println(ring && grid ? "Both capsids cleared." : "Something went wrong.");
    }

    private static boolean run(ICapsidShape shape, Set<Integer> resistant, List<Move> moves, IDisplay display) {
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
