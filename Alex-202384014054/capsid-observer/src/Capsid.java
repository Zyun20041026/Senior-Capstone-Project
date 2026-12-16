// Alex 202384014054

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * The SUBJECT of the Observer pattern: one virus capsid, a ring of proteins.
 *
 * It keeps a list of observers. Every time something happens (a protein is
 * locked, a miss, the capsid is cleared or lost), it sends a CapsidEvent to
 * every observer on the list. It does not know who the observers are or what
 * they do with the event. It only knows the ICapsidObserver interface.
 *
 * The rules are the same as in Capsid Lockdown, without flags, to keep the
 * example small:
 *   - dosing a normal protein locks it, and it shows how many resistant
 *     proteins touch it;
 *   - dosing a resistant protein is a miss;
 *   - the capsid is cleared when every normal protein is locked;
 *   - after three misses the game is lost.
 */
public class Capsid {
    public static final int MAX_MISSES = 3;

    private final int size;
    private final boolean[] resistant;
    private final boolean[] dosed;
    private final List<ICapsidObserver> observers = new ArrayList<>();
    private int misses = 0;
    private boolean over = false;

    public Capsid(int size, Set<Integer> resistantProteins) {
        if (size < 3) throw new IllegalArgumentException("a ring needs at least 3 proteins");
        this.size = size;
        this.resistant = new boolean[size];
        this.dosed = new boolean[size];
        for (int p : resistantProteins) {
            check(p);
            resistant[p] = true;
        }
    }

    // ---- The Observer part: add, remove, notify

    public void addObserver(ICapsidObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ICapsidObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(CapsidEvent event) {
        // Go through a copy of the list, so an observer can remove itself
        // while it is being told, without breaking the loop.
        for (ICapsidObserver observer : List.copyOf(observers)) {
            observer.update(event);
        }
    }

    // ---- The game

    /** Dose one protein. Nothing happens if it was dosed before or the game is over. */
    public void dose(int protein) {
        check(protein);
        if (over || dosed[protein]) return;
        dosed[protein] = true;

        if (resistant[protein]) {
            misses++;
            notifyObservers(CapsidEvent.miss(protein, misses));
            if (misses == MAX_MISSES) {
                over = true;
                notifyObservers(CapsidEvent.lost(misses));
            }
            return;
        }

        notifyObservers(CapsidEvent.locked(protein, resistantAround(protein), misses));
        if (allNormalLocked()) {
            over = true;
            notifyObservers(CapsidEvent.cleared(misses));
        }
    }

    public boolean isOver() {
        return over;
    }

    private int resistantAround(int protein) {
        int before = (protein + size - 1) % size;
        int after = (protein + 1) % size;
        return (resistant[before] ? 1 : 0) + (resistant[after] ? 1 : 0);
    }

    private boolean allNormalLocked() {
        for (int i = 0; i < size; i++) if (!resistant[i] && !dosed[i]) return false;
        return true;
    }

    private void check(int protein) {
        if (protein < 0 || protein >= size) {
            throw new IllegalArgumentException("protein " + protein + " is not on this capsid");
        }
    }
}
