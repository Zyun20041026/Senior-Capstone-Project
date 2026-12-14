// Alex 202384014054

/** Dose one protein to lock it. */
public record DoseMove(int protein) implements IMove {
    @Override
    public void applyTo(ICapsidControl capsid) {
        capsid.dose(protein);
    }

    @Override
    public String label() {
        return "dose " + protein;
    }
}
