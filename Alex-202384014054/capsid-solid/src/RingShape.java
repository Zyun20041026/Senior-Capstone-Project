// Alex 202384014054

/** Proteins in a closed ring: each one touches the one before and after it. */
public class RingShape implements ICapsidShape {
    private final int count;

    public RingShape(int count) {
        if (count < 3) throw new IllegalArgumentException("a ring needs at least 3 proteins");
        this.count = count;
    }

    @Override
    public String name() {
        return "Ring of " + count;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public int[] neighbours(int protein) {
        return new int[] { (protein + count - 1) % count, (protein + 1) % count };
    }
}
