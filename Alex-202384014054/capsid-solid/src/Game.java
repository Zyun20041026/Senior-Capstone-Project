// Alex 202384014054

import java.util.List;

/**
 * Plays a list of moves on a capsid and shows each step.
 *
 * S (Single Responsibility): it only runs the moves in order. The rules are
 * in Capsid and the printing is in TextDisplay.
 *
 * D (Dependency Inversion): it only knows three interfaces (CapsidControl,
 * CapsidView and Display). Main creates the real objects and passes them
 * in through the constructor. This is called constructor injection.
 */
public class Game {
    private final CapsidControl control;
    private final CapsidView view;
    private final Display display;

    public Game(CapsidControl control, CapsidView view, Display display) {
        this.control = control;
        this.view = view;
        this.display = display;
    }

    /** Returns true if the capsid was cleared. */
    public boolean play(List<Move> moves) {
        display.show(view, "Start: " + view.shapeName());
        for (Move move : moves) {
            if (move.kind() == Move.Kind.DOSE) control.dose(move.protein());
            else control.flag(move.protein());
            display.show(view, "After " + move + " (misses: " + view.misses() + ")");
            if (view.isCleared()) {
                display.show(view, "Capsid locked down!");
                return true;
            }
        }
        display.show(view, "Moves used up. The capsid is not cleared yet.");
        return false;
    }
}
