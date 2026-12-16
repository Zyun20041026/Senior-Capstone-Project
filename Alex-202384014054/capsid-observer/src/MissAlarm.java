// Alex 202384014054

import java.io.PrintStream;

/**
 * Observer 3: only cares about misses. It ignores every other event, which
 * shows that each observer decides for itself what to do with an event.
 */
public class MissAlarm implements ICapsidObserver {
    private final PrintStream out;

    public MissAlarm(PrintStream out) {
        this.out = out;
    }

    @Override
    public void update(CapsidEvent event) {
        switch (event.type()) {
            case MISS -> out.println("  [MissAlarm] warning: miss " + event.misses()
                    + " of " + Capsid.MAX_MISSES);
            case LOST -> out.println("  [MissAlarm] game over: " + Capsid.MAX_MISSES + " misses");
            default -> { } // not interested
        }
    }
}
