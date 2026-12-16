// Alex 202384014054

import java.io.PrintStream;

/**
 * Observer 2: plays a sound for every event. The real game makes sound in
 * the browser; this proof of concept only prints the name of the sound.
 * Main removes this observer halfway, like a player who turns the sound off.
 */
public class SoundEffects implements ICapsidObserver {
    private final PrintStream out;

    public SoundEffects(PrintStream out) {
        this.out = out;
    }

    @Override
    public void update(CapsidEvent event) {
        String sound = switch (event.type()) {
            case LOCKED -> "click";
            case MISS -> "buzz";
            case CLEARED -> "win tune";
            case LOST -> "low tone";
        };
        out.println("  [Sound] " + sound);
    }
}
