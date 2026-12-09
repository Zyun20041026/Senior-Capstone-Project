// Alex 202384014054

/**
 * The two things a player can do to a capsid.
 *
 * I (Interface Segregation): this is kept apart from ICapsidView, so code
 * that only reads never has to know about these methods.
 */
public interface ICapsidControl {
    /** Lock a protein. Dosing a resistant protein is a miss. */
    void dose(int protein);

    /** Mark (or unmark) a protein you think is resistant. */
    void flag(int protein);
}
