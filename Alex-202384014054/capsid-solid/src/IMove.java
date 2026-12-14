// Alex 202384014054

/**
 * One thing a player can do.
 *
 * O (Open/Closed): each kind of move is its own class and knows how to do
 * itself, so Game needs no if/else for the kinds of move. To add a new
 * move, write a new class that implements this interface.
 */
public interface IMove {
    void applyTo(ICapsidControl capsid);

    /** Short text for the display, such as "dose 3". */
    String label();
}
