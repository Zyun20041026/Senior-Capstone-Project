// Alex 202384014054

import java.util.ArrayList;
import java.util.List;

/**
 * Checks that a shape keeps the promises written in ICapsidShape.
 *
 * L (Liskov Substitution): a new shape can only replace another one safely
 * if it behaves the way ICapsidShape promises. If a shape breaks a promise,
 * Capsid would show wrong numbers, so we check every shape before using it.
 */
public final class ShapeCheck {
    private ShapeCheck() {
    }

    /** Returns the broken promises. An empty list means the shape is fine. */
    public static List<String> problems(ICapsidShape shape) {
        List<String> found = new ArrayList<>();
        for (int a = 0; a < shape.size(); a++) {
            for (int b : shape.neighbours(a)) {
                if (b < 0 || b >= shape.size()) {
                    found.add(a + " has neighbour " + b + ", which is not on the capsid");
                } else if (b == a) {
                    found.add(a + " is its own neighbour");
                } else if (!contains(shape.neighbours(b), a)) {
                    found.add(a + " touches " + b + ", but " + b + " does not touch " + a);
                }
            }
        }
        return found;
    }

    private static boolean contains(int[] list, int value) {
        for (int x : list) if (x == value) return true;
        return false;
    }
}
