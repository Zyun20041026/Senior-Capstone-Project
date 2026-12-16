// Alex 202384014054

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Small tests without any library. Run them with:
 *   java -cp out CapsidObserverTest
 * Each test prints PASS or FAIL, and the program exits with code 1 if any fail.
 */
public class CapsidObserverTest {
    private static int failed = 0;

    public static void main(String[] args) {
        everyObserverIsTold();
        lockedEventShowsTheNumber();
        missIsSentAndCounted();
        clearedIsSentOnceAtTheEnd();
        thirdMissLosesTheGame();
        removedObserverHearsNothing();
        observerCanRemoveItself();
        sameProteinTwiceSendsNothing();
        scoreBoardKeepsTheScore();
        missAlarmOnlyCaresAboutMisses();
        System.out.println(failed == 0 ? "All tests passed." : failed + " test(s) failed.");
        if (failed > 0) System.exit(1);
    }

    // Two new observers, written here in the test (lambdas), both hear the
    // same event. Capsid did not change to support them.
    static void everyObserverIsTold() {
        Capsid c = new Capsid(8, Set.of(2, 5));
        List<CapsidEvent> first = new ArrayList<>();
        List<CapsidEvent> second = new ArrayList<>();
        c.addObserver(first::add);
        c.addObserver(second::add);
        c.dose(0);
        check("every observer is told", first.size() == 1 && second.size() == 1
                && first.get(0).equals(second.get(0)));
    }

    static void lockedEventShowsTheNumber() {
        Capsid c = new Capsid(8, Set.of(2, 5));
        List<CapsidEvent> events = new ArrayList<>();
        c.addObserver(events::add);
        c.dose(0);
        c.dose(1);
        CapsidEvent a = events.get(0);
        CapsidEvent b = events.get(1);
        check("a locked event shows the number", a.type() == CapsidEvent.Type.LOCKED && a.protein() == 0
                && a.resistantAround() == 0 && b.protein() == 1 && b.resistantAround() == 1);
    }

    static void missIsSentAndCounted() {
        Capsid c = new Capsid(8, Set.of(2, 5));
        List<CapsidEvent> events = new ArrayList<>();
        c.addObserver(events::add);
        c.dose(2);
        CapsidEvent e = events.get(0);
        check("a miss is sent and counted", events.size() == 1 && e.type() == CapsidEvent.Type.MISS
                && e.protein() == 2 && e.misses() == 1);
    }

    static void clearedIsSentOnceAtTheEnd() {
        Capsid c = new Capsid(3, Set.of(0));
        List<CapsidEvent> events = new ArrayList<>();
        c.addObserver(events::add);
        c.dose(1);
        boolean notYet = events.size() == 1 && !c.isOver();
        c.dose(2);
        c.dose(0); // the game is over, so this does nothing
        check("cleared is sent once, after the last normal protein", notYet && events.size() == 3
                && events.get(2).type() == CapsidEvent.Type.CLEARED && c.isOver());
    }

    static void thirdMissLosesTheGame() {
        Capsid c = new Capsid(6, Set.of(0, 2, 4));
        List<CapsidEvent> events = new ArrayList<>();
        c.addObserver(events::add);
        c.dose(0);
        c.dose(2);
        c.dose(4);
        c.dose(1); // the game is over, so this does nothing
        List<CapsidEvent.Type> types = events.stream().map(CapsidEvent::type).toList();
        check("the third miss loses the game", c.isOver() && types.equals(List.of(
                CapsidEvent.Type.MISS, CapsidEvent.Type.MISS, CapsidEvent.Type.MISS, CapsidEvent.Type.LOST)));
    }

    static void removedObserverHearsNothing() {
        Capsid c = new Capsid(8, Set.of(2, 5));
        List<CapsidEvent> events = new ArrayList<>();
        ICapsidObserver recorder = events::add;
        c.addObserver(recorder);
        c.dose(0);
        c.removeObserver(recorder);
        c.dose(1);
        check("a removed observer hears nothing more", events.size() == 1);
    }

    // An observer that unsubscribes itself the first time it is told. The
    // other observer must still be told, and nothing may crash.
    static void observerCanRemoveItself() {
        Capsid c = new Capsid(8, Set.of(2, 5));
        int[] onceCalls = { 0 };
        List<CapsidEvent> others = new ArrayList<>();
        c.addObserver(new ICapsidObserver() {
            @Override
            public void update(CapsidEvent event) {
                onceCalls[0]++;
                c.removeObserver(this);
            }
        });
        c.addObserver(others::add);
        c.dose(0);
        c.dose(1);
        check("an observer can remove itself while it is told", onceCalls[0] == 1 && others.size() == 2);
    }

    static void sameProteinTwiceSendsNothing() {
        Capsid c = new Capsid(8, Set.of(2, 5));
        List<CapsidEvent> events = new ArrayList<>();
        c.addObserver(events::add);
        c.dose(0);
        c.dose(0);
        c.dose(2);
        c.dose(2);
        check("dosing the same protein again sends nothing", events.size() == 2 && events.get(1).misses() == 1);
    }

    // The same moves as Main, with the score board printing into a buffer.
    static void scoreBoardKeepsTheScore() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        ScoreBoard score = new ScoreBoard(new PrintStream(buffer, true));
        Capsid c = new Capsid(8, Set.of(2, 5));
        c.addObserver(score);
        for (int p : new int[] { 0, 1, 2, 3, 4, 6, 7 }) c.dose(p);
        check("the score board keeps the score", score.locked() == 6 && score.misses() == 1
                && buffer.toString().contains("capsid cleared with 6 locked and 1 miss(es)"));
    }

    static void missAlarmOnlyCaresAboutMisses() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        Capsid c = new Capsid(8, Set.of(2, 5));
        c.addObserver(new MissAlarm(new PrintStream(buffer, true)));
        c.dose(0);
        boolean quietOnLock = buffer.size() == 0;
        c.dose(2);
        check("the miss alarm only reacts to misses", quietOnLock
                && buffer.toString().contains("warning: miss 1 of 3"));
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) failed++;
    }
}
