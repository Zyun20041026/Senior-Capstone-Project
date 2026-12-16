// Alex 202384014054

import java.io.PrintStream;

/** Observer 1: keeps the score and prints it after every event. */
public class ScoreBoard implements ICapsidObserver {
    private final PrintStream out;
    private int locked = 0;
    private int misses = 0;

    public ScoreBoard(PrintStream out) {
        this.out = out;
    }

    @Override
    public void update(CapsidEvent event) {
        misses = event.misses();
        switch (event.type()) {
            case LOCKED -> {
                locked++;
                out.println("  [ScoreBoard] protein " + event.protein() + " locked, shows "
                        + event.resistantAround() + " | locked " + locked + ", misses " + misses);
            }
            case MISS -> out.println("  [ScoreBoard] protein " + event.protein()
                    + " was resistant | locked " + locked + ", misses " + misses);
            case CLEARED -> out.println("  [ScoreBoard] capsid cleared with " + locked
                    + " locked and " + misses + " miss(es)");
            case LOST -> out.println("  [ScoreBoard] capsid lost with " + locked + " locked");
        }
    }

    public int locked() {
        return locked;
    }

    public int misses() {
        return misses;
    }
}
