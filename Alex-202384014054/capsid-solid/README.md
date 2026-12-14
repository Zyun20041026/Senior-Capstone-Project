<!-- Alex 202384014054 -->

# Capsid SOLID: a SOLID proof of concept in Java

**Student:** Alex (Student ID: 202384014054)<br>
**Homework:** "Write me some code in SOLID, push it on GitHub" (class of Dec 9, 2026)<br>
**AI use:** written with Claude Code (Claude Opus 5.5), see [../AI_USE.md](../AI_USE.md)

This is a small text version of my course project,
[Capsid Lockdown](../capsid-lockdown/), written in Java to practise the
five SOLID design principles. It uses the main rules of the game (the real
game also opens safe areas by itself and ends after three misses):

- A virus shell (capsid) is made of proteins. A few of them are resistant.
- When you **dose** a normal protein, it locks and shows a number: how many
  resistant proteins touch it.
- You **flag** the proteins you think are resistant.
- Dosing a resistant protein is a **miss**.
- The capsid is cleared when every normal protein is locked.

The program plays two capsids (a ring of 8 and a 3 x 3 grid) with fixed
moves and prints every step. After the first dose, every move can be worked
out from the numbers and the total number of resistant proteins. The
reasoning is in the comments in `src/Main.java`.

## How to Run It

You need Java 17 or newer (`javac` and `java`). From this folder
(`Alex-202384014054/capsid-solid/`):

```bash
javac -d out src/*.java tests/*.java
```

```bash
java -cp out Main
```

```bash
java -cp out CapsidTest
```

The first command compiles everything into `out/`. The second plays the
two capsids. The third runs 10 small tests and prints PASS or FAIL for each.

Part of the output of `Main`:

```text
After dose 1 (misses: 0)
  [0] [1] [ ] [ ] [ ] [ ] [ ] [ ]
   0   1   2   3   4   5   6   7    <- protein numbers
```

`[ ]` hidden, `[1]` locked (the number of resistant neighbours), `[F]`
flagged, `[X]` a resistant protein that was dosed by mistake.

## The Classes

Interface names start with **I** (`ICapsidShape`, `IDisplay` ...), the
same way as `IJump` and `IMessenger` in class, so it is easy to see which
types are abstract.

```mermaid
classDiagram
    class ICapsidShape {
        <<interface>>
        name()
        size()
        neighbours(protein)
    }
    class ICapsidView {
        <<interface>>
        isLocked() isFlagged()
        resistantAround() isCleared()
    }
    class ICapsidControl {
        <<interface>>
        dose(protein)
        flag(protein)
    }
    class IDisplay {
        <<interface>>
        show(view, message)
    }
    class IMove {
        <<interface>>
        applyTo(control)
        label()
    }
    ICapsidShape <|.. RingShape
    ICapsidShape <|.. GridShape
    ICapsidView <|.. Capsid
    ICapsidControl <|.. Capsid
    IDisplay <|.. TextDisplay
    IMove <|.. DoseMove
    IMove <|.. FlagMove
    Capsid o-- ICapsidShape : given in constructor
    Game --> ICapsidControl
    Game --> ICapsidView
    Game --> IDisplay
    Game ..> IMove : plays
    TextDisplay --> ICapsidView
    Main ..> Game : creates and connects
```

| File | Its one job |
| --- | --- |
| `src/ICapsidShape.java` | interface: how many proteins and which ones touch |
| `src/RingShape.java` | proteins in a ring |
| `src/GridShape.java` | proteins in a grid |
| `src/ICapsidView.java` | interface: read the capsid |
| `src/ICapsidControl.java` | interface: dose and flag |
| `src/Capsid.java` | the state of the proteins and the rules |
| `src/IDisplay.java` | interface: show the game somewhere |
| `src/TextDisplay.java` | show the game as text |
| `src/IMove.java` | interface: one thing a player can do |
| `src/DoseMove.java` | dose a protein |
| `src/FlagMove.java` | flag a protein |
| `src/Game.java` | play a list of moves in order |
| `src/ShapeCheck.java` | check that a shape keeps the `ICapsidShape` promises |
| `src/Main.java` | create the objects, connect them and play |
| `tests/CapsidTest.java` | 10 tests, no library needed |

## Where Each SOLID Principle Is

### S: Single Responsibility

Each class has one job (see the table above). For example, `Capsid` knows
the rules but never prints, and `TextDisplay` prints but knows no rules. If
I want to change how the board looks, I only change `TextDisplay`. If I
change a rule, I only change `Capsid`.

### O: Open/Closed

`ICapsidShape` is an interface. `Capsid` and `Game` work with any shape.
`RingShape` and `GridShape` are separate classes, and neither `Capsid` nor
`Game` has any code for a particular shape.

Moves work the same way. `Game` has no `if (dose) ... else (flag) ...`. It
only calls `move.applyTo(...)`, and each `IMove` class knows what to do,
like the payment classes in class, where each kind of payment knows how to
pay.

Two tests show this: `a new shape works without changing Capsid` adds a
straight line, and `a new move works without changing Game` adds a move
that flags two proteins at once. Both are written inside the test file. The
code is open for extension and closed for modification.

### L: Liskov Substitution

Any shape must be able to replace any other shape. For that, every shape
keeps the promises written in `ICapsidShape`: the neighbour numbers are on
the capsid, a protein is not its own neighbour, and if A touches B then B
touches A. `ShapeCheck` tests these promises, and `Main` runs it before
using a shape. The test `a broken shape is caught` makes a "one-way" shape
that breaks the last promise and shows that it is rejected. Such a shape
would make `Capsid` show wrong numbers.

### I: Interface Segregation

The capsid is split into two small interfaces: `ICapsidView` (read) and
`ICapsidControl` (dose and flag). `TextDisplay` only gets `ICapsidView`, so
it does not have to know about moves and cannot change the game by mistake.

### D: Dependency Inversion

`Game` depends only on interfaces: `ICapsidControl`, `ICapsidView`,
`IDisplay` and `IMove`. It never creates a real capsid or a real display. `Main` creates
them and passes them in through the constructor (constructor injection).
`Capsid` gets its `ICapsidShape` the same way. The test `game works with
any display` passes a fake display that only remembers the messages, and
`Game` works without any change. A window or web page display could be
added later in the same way.

## Relationships

- **Association:** `TextDisplay.show()` uses an `ICapsidView` only while it
  prints; it does not keep it.
- **Aggregation:** `Capsid` has an `ICapsidShape`, and `Game` has an
  `IDisplay`, but they are created outside and passed in, so they can live
  without the object that holds them.
- **Composition:** the `state` and `resistant` arrays are created inside
  `Capsid` and disappear with it.
