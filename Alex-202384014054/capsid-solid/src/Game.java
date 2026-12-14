// Alex 202384014054

import java.util.List;

/**
 * Plays a list of moves on a capsid and shows each step.
 *
 * S (Single Responsibility): it only runs the moves in order. The rules are
 * in Capsid and the printing is in TextDisplay.
 *
 * O (Open/Closed): it never asks what kind of move it has. Each move knows
 * how to do itself, so new moves do not change this class.
 *
 * D (Dependency Inversion): it only knows interfaces (ICapsidControl,
 * ICapsidView, IDisplay and IMove). Main creates the real capsid and display
 * and passes them in through the constructor (constructor injection).
 */
public class Game {
    private final ICapsidControl control;
    private final ICapsidView view;
    private final IDisplay display;

    public Game(ICapsidControl control, ICapsidView view, IDisplay display) {
        this.control = control;
        this.view = view;
        this.display = display;
    }

    /** Returns true if the capsid was cleared. */
    public boolean play(List<IMove> moves) {
        display.show(view, "Start: " + view.shapeName() + ", resistant proteins: " + view.resistantTotal());
        for (IMove move : moves) {
            move.applyTo(control);
            display.show(view, "After " + move.label() + " (misses: " + view.misses() + ")");
            if (view.isCleared()) {
                display.show(view, "Capsid locked down!");
                return true;
            }
        }
        display.show(view, "Moves used up. The capsid is not cleared yet.");
        return false;
    }
}
