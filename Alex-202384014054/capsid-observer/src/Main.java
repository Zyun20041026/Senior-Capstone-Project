// Alex 202384014054

import java.util.Set;

/**
 * Plays one capsid (a ring of 8 proteins, with 2 and 5 resistant) and lets
 * three observers react to what happens.
 *
 * Lines that start with ">" are printed here, by Main. Every indented line
 * is printed by an observer, not by Capsid: Capsid itself prints nothing.
 */
public class Main {
    public static void main(String[] args) {
        Capsid capsid = new Capsid(8, Set.of(2, 5));

        // Subscribe the observers. They are told in this order.
        ScoreBoard score = new ScoreBoard(System.out);
        SoundEffects sound = new SoundEffects(System.out);
        MissAlarm alarm = new MissAlarm(System.out);
        capsid.addObserver(score);
        capsid.addObserver(sound);
        capsid.addObserver(alarm);

        dose(capsid, 0);
        dose(capsid, 1);
        dose(capsid, 2); // a miss on purpose, to show the miss events

        System.out.println("> The player turns the sound off: removeObserver(sound)");
        capsid.removeObserver(sound);

        dose(capsid, 3);
        dose(capsid, 4);
        dose(capsid, 6);
        dose(capsid, 7); // the last normal protein, so the capsid is cleared
    }

    private static void dose(Capsid capsid, int protein) {
        System.out.println("> dose " + protein);
        capsid.dose(protein);
    }
}
