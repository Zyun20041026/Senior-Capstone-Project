// Alex 202384014054

/**
 * Read-only questions about a capsid.
 *
 * I (Interface Segregation): the display only needs to read, so it only
 * gets this small interface. It cannot dose or flag anything by mistake.
 */
public interface ICapsidView {
    String shapeName();

    int size();

    boolean isLocked(int protein);

    boolean isFlagged(int protein);

    boolean isExposed(int protein);

    /** How many resistant proteins touch this one (the number the player reads). */
    int resistantAround(int protein);

    int misses();

    boolean isCleared();
}
