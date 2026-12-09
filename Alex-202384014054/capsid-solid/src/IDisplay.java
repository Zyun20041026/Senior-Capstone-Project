// Alex 202384014054

/**
 * Somewhere to show the game.
 *
 * D (Dependency Inversion): Game talks to this interface, not to the
 * console. A window or web page could implement it later, and Game would
 * not change.
 */
public interface IDisplay {
    void show(ICapsidView capsid, String message);
}
