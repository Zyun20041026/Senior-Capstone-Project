<!-- Alex 202384014054 -->

# Capsid Observer: the Observer pattern in Java

**Student:** Alex (Student ID: 202384014054)<br>
**Homework:** SCP8, "choose a pattern from
[iluwatar/java-design-patterns](https://github.com/iluwatar/java-design-patterns),
study it, and implement it with your own example as a P.O.C." (class of Dec 16, 2026)<br>
**Pattern:** [Observer](https://github.com/iluwatar/java-design-patterns/tree/master/observer)
(a behavioral pattern, one of the Gang of Four patterns)<br>
**AI use:** written with Claude Code (Claude Opus 5.5), see [../AI_USE.md](../AI_USE.md)

## What the Observer Pattern Is

One object, the **subject**, keeps a list of other objects, the
**observers**. When something changes in the subject, it tells every
observer on the list by calling one method on each of them. The subject
does not know what the observers are or what they do. It only knows their
interface. Observers can be added and removed while the program runs.

In the iluwatar example the subject is `Weather` and the observers are
`Orcs` and `Hobbits`. Every time the weather changes, both races are told.

## My Example

I used my course project, [Capsid Lockdown](../capsid-lockdown/). The
subject is a virus capsid (a ring of proteins). When the player doses a
protein, three observers react, and none of them is known to the capsid:

- `ScoreBoard` prints the score after every event.
- `SoundEffects` "plays" a sound (it prints the name of the sound). Halfway
  through, `Main` removes it, like a player who turns the sound off.
- `MissAlarm` only cares about misses and ignores everything else.

The rules are the same as in the game, without flags to keep it small:
dosing a normal protein locks it and shows how many resistant proteins
touch it, dosing a resistant protein is a miss, the capsid is cleared when
every normal protein is locked, and three misses lose the game.

| In the iluwatar example | In my example | Role |
| --- | --- | --- |
| `Weather` | `Capsid` | subject: keeps the list and tells everyone |
| `WeatherObserver` | `ICapsidObserver` | the observer interface, one method `update(...)` |
| `Orcs`, `Hobbits` | `ScoreBoard`, `SoundEffects`, `MissAlarm` | the observers |
| `WeatherType` | `CapsidEvent` | what is sent to the observers |
| `timePasses()` | `dose(protein)` | the action that changes the subject |
| `App` | `Main` | creates the objects and subscribes the observers |

```mermaid
classDiagram
    class ICapsidObserver {
        <<interface>>
        update(event)
    }
    class Capsid {
        addObserver(observer)
        removeObserver(observer)
        dose(protein)
        -notifyObservers(event)
    }
    class CapsidEvent {
        <<record>>
        type
        protein
        resistantAround
        misses
    }
    ICapsidObserver <|.. ScoreBoard
    ICapsidObserver <|.. SoundEffects
    ICapsidObserver <|.. MissAlarm
    Capsid o-- "0..*" ICapsidObserver : tells
    Capsid ..> CapsidEvent : sends
    Main ..> Capsid : creates, subscribes observers
```

| File | Its job |
| --- | --- |
| `src/ICapsidObserver.java` | the observer interface |
| `src/CapsidEvent.java` | one event: LOCKED, MISS, CLEARED or LOST, with the details |
| `src/Capsid.java` | the subject: the rules, plus add / remove / notify observers |
| `src/ScoreBoard.java` | observer: keeps and prints the score |
| `src/SoundEffects.java` | observer: a sound for every event |
| `src/MissAlarm.java` | observer: warns about misses only |
| `src/Main.java` | plays one capsid with the three observers |
| `tests/CapsidObserverTest.java` | 10 tests, no library needed |

## How to Run It

You need Java 17 or newer (`javac` and `java`). From this folder
(`Alex-202384014054/capsid-observer/`):

```bash
javac -d out src/*.java tests/*.java
```

```bash
java -cp out Main
```

```bash
java -cp out CapsidObserverTest
```

The first command compiles everything into `out/`. The second plays one
capsid. The third runs 10 small tests and prints PASS or FAIL for each.

Output of `Main`. Lines with `>` are printed by `Main`. Every indented line
is printed by an observer. `Capsid` itself prints nothing.

```text
> dose 0
  [ScoreBoard] protein 0 locked, shows 0 | locked 1, misses 0
  [Sound] click
> dose 1
  [ScoreBoard] protein 1 locked, shows 1 | locked 2, misses 0
  [Sound] click
> dose 2
  [ScoreBoard] protein 2 was resistant | locked 2, misses 1
  [Sound] buzz
  [MissAlarm] warning: miss 1 of 3
> The player turns the sound off: removeObserver(sound)
> dose 3
  [ScoreBoard] protein 3 locked, shows 1 | locked 3, misses 1
> dose 4
  [ScoreBoard] protein 4 locked, shows 1 | locked 4, misses 1
> dose 6
  [ScoreBoard] protein 6 locked, shows 1 | locked 5, misses 1
> dose 7
  [ScoreBoard] protein 7 locked, shows 0 | locked 6, misses 1
  [ScoreBoard] capsid cleared with 6 locked and 1 miss(es)
```

After the sound is turned off, there is no more `[Sound]` line, and
nothing in `Capsid` had to change for that.

## What I Learned From It

- **Loose coupling.** `Capsid` only knows `ICapsidObserver`. To add a new
  reaction (for example saving the best score), I write a new observer
  class. `Capsid` does not change (Open/Closed). The test `every observer is
  told` adds two observers written inside the test.
- **Add and remove while running.** `removeObserver(sound)` turns the
  sound off in the middle of the game. The test `a removed observer hears
  nothing more` checks it.
- **A trap: removing yourself during the loop.** If an observer removes
  itself while the capsid is going through the list, a plain loop can skip
  the next observer or crash with a `ConcurrentModificationException`. `notifyObservers` goes through a copy of the list
  (`List.copyOf`), and the test `an observer can remove itself while it is
  told` checks that the other observer is still told.
- **Order.** Observers are told in the order they were added. The iluwatar
  page warns that the order is not part of the pattern, so an observer
  should not depend on another one running first.
- **Observers must be removed.** The iluwatar page also warns that an
  observer that is never removed stays in memory, because the subject still
  holds it.
- **Link to MVC.** In MVC, the view watches the model in the same way: the
  model tells its views when it changes. Here `ScoreBoard` acts like a small
  view of the capsid.

Source for the pattern: the
[Observer page](https://github.com/iluwatar/java-design-patterns/tree/master/observer)
in iluwatar/java-design-patterns (read on Dec 16, 2026).
