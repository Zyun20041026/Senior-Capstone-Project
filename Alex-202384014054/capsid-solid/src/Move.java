// Alex 202384014054

/** One player move: dose or flag a protein. */
public record Move(Kind kind, int protein) {
    public enum Kind { DOSE, FLAG }

    public static Move dose(int protein) {
        return new Move(Kind.DOSE, protein);
    }

    public static Move flag(int protein) {
        return new Move(Kind.FLAG, protein);
    }

    @Override
    public String toString() {
        return (kind == Kind.DOSE ? "dose " : "flag ") + protein;
    }
}
