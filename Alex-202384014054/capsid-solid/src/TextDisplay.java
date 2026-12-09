// Alex 202384014054

/**
 * Prints the capsid as text, one protein per box:
 *   [ ]  hidden
 *   [2]  locked, with the number of resistant neighbours
 *   [F]  flagged as resistant
 *   [X]  a resistant protein that was dosed by mistake
 *
 * S (Single Responsibility): printing is its only job.
 * I (Interface Segregation): it only uses ICapsidView, the read-only part.
 */
public class TextDisplay implements IDisplay {
    @Override
    public void show(ICapsidView capsid, String message) {
        StringBuilder boxes = new StringBuilder();
        StringBuilder numbers = new StringBuilder();
        for (int i = 0; i < capsid.size(); i++) {
            String box;
            if (capsid.isLocked(i)) box = "[" + capsid.resistantAround(i) + "]";
            else if (capsid.isFlagged(i)) box = "[F]";
            else if (capsid.isExposed(i)) box = "[X]";
            else box = "[ ]";
            boxes.append(box).append(' ');
            numbers.append(String.format(" %-3d", i));
        }
        System.out.println(message);
        System.out.println("  " + boxes);
        System.out.println("  " + numbers + "  <- protein numbers");
    }
}
