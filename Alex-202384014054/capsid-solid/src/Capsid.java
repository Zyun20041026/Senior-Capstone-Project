// Alex 202384014054

import java.util.Set;

/**
 * One virus capsid and the game rules.
 *
 * S (Single Responsibility): this class only keeps the state of the
 * proteins and applies the rules. It does not print and it does not decide
 * which moves to make.
 *
 * D (Dependency Inversion): it works with any ICapsidShape. The shape is
 * given to it from outside (constructor injection), so this class never
 * says "new RingShape" or "new GridShape".
 */
public class Capsid implements ICapsidView, ICapsidControl {
    private enum State { HIDDEN, LOCKED, FLAGGED, EXPOSED }

    private final ICapsidShape shape;
    private final boolean[] resistant;
    private final State[] state;
    private int misses = 0;

    public Capsid(ICapsidShape shape, Set<Integer> resistantProteins) {
        this.shape = shape;
        this.resistant = new boolean[shape.size()];
        this.state = new State[shape.size()];
        for (int i = 0; i < state.length; i++) state[i] = State.HIDDEN;
        for (int p : resistantProteins) {
            check(p);
            resistant[p] = true;
        }
    }

    // ---- ICapsidControl

    @Override
    public void dose(int protein) {
        check(protein);
        if (state[protein] != State.HIDDEN) return;
        if (resistant[protein]) {
            misses++;
            state[protein] = State.EXPOSED;
        } else {
            state[protein] = State.LOCKED;
        }
    }

    @Override
    public void flag(int protein) {
        check(protein);
        if (state[protein] == State.HIDDEN) state[protein] = State.FLAGGED;
        else if (state[protein] == State.FLAGGED) state[protein] = State.HIDDEN;
    }

    // ---- ICapsidView

    @Override
    public String shapeName() {
        return shape.name();
    }

    @Override
    public int size() {
        return shape.size();
    }

    @Override
    public boolean isLocked(int protein) {
        check(protein);
        return state[protein] == State.LOCKED;
    }

    @Override
    public boolean isFlagged(int protein) {
        check(protein);
        return state[protein] == State.FLAGGED;
    }

    @Override
    public boolean isExposed(int protein) {
        check(protein);
        return state[protein] == State.EXPOSED;
    }

    @Override
    public int resistantAround(int protein) {
        check(protein);
        int count = 0;
        for (int n : shape.neighbours(protein)) if (resistant[n]) count++;
        return count;
    }

    @Override
    public int resistantTotal() {
        int count = 0;
        for (boolean r : resistant) if (r) count++;
        return count;
    }

    @Override
    public int misses() {
        return misses;
    }

    @Override
    public boolean isCleared() {
        for (int i = 0; i < state.length; i++) if (!resistant[i] && state[i] != State.LOCKED) return false;
        return true;
    }

    private void check(int protein) {
        if (protein < 0 || protein >= shape.size()) {
            throw new IllegalArgumentException("protein " + protein + " is not on this capsid");
        }
    }
}
