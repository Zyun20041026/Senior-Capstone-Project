// Alex 202384014054

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Small tests without any library. Run them with:
 *   java -cp out CapsidTest
 * Each test prints PASS or FAIL, and the program exits with code 1 if any fail.
 */
public class CapsidTest {
    private static int failed = 0;

    public static void main(String[] args) {
        ringNumbers();
        gridNumbers();
        dosingResistantIsAMiss();
        flagTurnsOnAndOff();
        clearedOnlyWhenAllNormalProteinsLocked();
        goodShapesPassTheCheck();
        brokenShapeFailsTheCheck();
        newShapeWorksWithoutChangingCapsid();
        newMoveWorksWithoutChangingGame();
        gameWorksWithAnyDisplay();
        System.out.println(failed == 0 ? "All tests passed." : failed + " test(s) failed.");
        if (failed > 0) System.exit(1);
    }

    static void ringNumbers() {
        Capsid c = new Capsid(new RingShape(8), Set.of(2, 5));
        check("ring numbers", c.resistantAround(0) == 0 && c.resistantAround(1) == 1
                && c.resistantAround(3) == 1 && c.resistantAround(4) == 1 && c.resistantAround(7) == 0);
    }

    static void gridNumbers() {
        Capsid c = new Capsid(new GridShape(3, 3), Set.of(4));
        check("grid numbers", c.resistantAround(0) == 0 && c.resistantAround(1) == 1 && c.resistantAround(8) == 0);
    }

    static void dosingResistantIsAMiss() {
        Capsid c = new Capsid(new RingShape(4), Set.of(1));
        c.dose(1);
        check("dosing a resistant protein is a miss", c.misses() == 1 && c.isExposed(1) && !c.isLocked(1));
    }

    static void flagTurnsOnAndOff() {
        Capsid c = new Capsid(new RingShape(4), Set.of(1));
        c.flag(1);
        boolean on = c.isFlagged(1);
        c.flag(1);
        check("flag turns on and off", on && !c.isFlagged(1));
    }

    static void clearedOnlyWhenAllNormalProteinsLocked() {
        Capsid c = new Capsid(new RingShape(3), Set.of(0));
        c.dose(1);
        boolean early = c.isCleared();
        c.dose(2);
        check("cleared only when every normal protein is locked", !early && c.isCleared());
    }

    // L: the shapes we ship keep the ICapsidShape promises.
    static void goodShapesPassTheCheck() {
        check("ring and grid keep the shape promises",
                ShapeCheck.problems(new RingShape(8)).isEmpty() && ShapeCheck.problems(new GridShape(4, 3)).isEmpty());
    }

    // L: a shape where 0 touches 1 but 1 does not touch 0 breaks a promise,
    // so it must not be used in place of a real shape.
    static void brokenShapeFailsTheCheck() {
        ICapsidShape oneWay = new ICapsidShape() {
            public String name() { return "One-way"; }
            public int size() { return 2; }
            public int[] neighbours(int p) { return p == 0 ? new int[] { 1 } : new int[0]; }
        };
        check("a broken shape is caught", !ShapeCheck.problems(oneWay).isEmpty());
    }

    // O: a brand-new shape (a straight line) is added here, in the test,
    // and Capsid works with it without any change.
    static void newShapeWorksWithoutChangingCapsid() {
        ICapsidShape line = new ICapsidShape() {
            public String name() { return "Line of 3"; }
            public int size() { return 3; }
            public int[] neighbours(int p) {
                if (p == 0) return new int[] { 1 };
                if (p == 2) return new int[] { 1 };
                return new int[] { 0, 2 };
            }
        };
        Capsid c = new Capsid(line, Set.of(2));
        check("a new shape works without changing Capsid",
                ShapeCheck.problems(line).isEmpty() && c.resistantAround(1) == 1 && c.resistantAround(0) == 0);
    }

    // O: a brand-new kind of move (flag two proteins at once) is added here,
    // in the test, and Game plays it without any change.
    static void newMoveWorksWithoutChangingGame() {
        IMove flagTwo = new IMove() {
            public void applyTo(ICapsidControl capsid) { capsid.flag(0); capsid.flag(1); }
            public String label() { return "flag 0 and 1"; }
        };
        Capsid c = new Capsid(new RingShape(4), Set.of(0, 1));
        new Game(c, c, (capsid, message) -> { }).play(List.of(flagTwo));
        check("a new move works without changing Game", c.isFlagged(0) && c.isFlagged(1) && !c.isFlagged(2));
    }

    // D: Game only knows the IDisplay interface, so a fake display that just
    // remembers the messages can be passed in instead of the console.
    static void gameWorksWithAnyDisplay() {
        List<String> messages = new ArrayList<>();
        IDisplay fake = (capsid, message) -> messages.add(message);
        Capsid c = new Capsid(new RingShape(3), Set.of(0));
        boolean cleared = new Game(c, c, fake).play(List.of(new FlagMove(0), new DoseMove(1), new DoseMove(2)));
        check("game works with any display", cleared && messages.get(messages.size() - 1).equals("Capsid locked down!"));
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) failed++;
    }
}
