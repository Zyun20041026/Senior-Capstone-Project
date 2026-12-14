// Alex 202384014054

/** Flag one protein as resistant. */
public record FlagMove(int protein) implements IMove {
    @Override
    public void applyTo(ICapsidControl capsid) {
        capsid.flag(protein);
    }

    @Override
    public String label() {
        return "flag " + protein;
    }
}
