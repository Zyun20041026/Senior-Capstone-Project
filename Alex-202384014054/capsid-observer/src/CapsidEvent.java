// Alex 202384014054

/**
 * What the capsid sends to its observers when something happens.
 * In the iluwatar example the weather sends a WeatherType; here the capsid
 * sends one of these.
 *
 * @param type            what happened
 * @param protein         the protein that was dosed, or -1 when the event is
 *                        about the whole capsid (CLEARED, LOST)
 * @param resistantAround for LOCKED: the number the locked protein shows
 *                        (how many resistant proteins touch it); otherwise 0
 * @param misses          how many misses so far
 */
public record CapsidEvent(Type type, int protein, int resistantAround, int misses) {

    public enum Type { LOCKED, MISS, CLEARED, LOST }

    public static CapsidEvent locked(int protein, int resistantAround, int misses) {
        return new CapsidEvent(Type.LOCKED, protein, resistantAround, misses);
    }

    public static CapsidEvent miss(int protein, int misses) {
        return new CapsidEvent(Type.MISS, protein, 0, misses);
    }

    public static CapsidEvent cleared(int misses) {
        return new CapsidEvent(Type.CLEARED, -1, 0, misses);
    }

    public static CapsidEvent lost(int misses) {
        return new CapsidEvent(Type.LOST, -1, 0, misses);
    }
}
