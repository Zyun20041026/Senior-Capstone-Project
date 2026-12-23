<!-- Alex 202384014054 -->

# Capstone Project: Capsid Lockdown

**Student:** Alex (Student ID: 202384014054)<br>
**Project:** [`capsid-lockdown/`](capsid-lockdown/), version v0.2<br>
**AI use:** I used Claude Code (Claude Fable 5.2, Claude Opus 5.5 and Claude Opus 5.6). Details in [AI_USE.md](AI_USE.md).

## This Week (Week 9, Dec 23, 2026)

**Topic in class:** user interface (UI), API and data formats.<br>
**What I did:** I took my answers to the three SCP9 questions and built them
into my game. This is version v0.2.

### My Answers, and Where They Are in the Game

| SCP9 question | My answer | What changed in the game |
| --- | --- | --- |
| 1. How can you improve your UI/GUI? | Bigger text and buttons, stronger contrast, and full names on phones. | The smallest menu text went from 8.5 px to 12 px. Grey text is lighter. Virus names are never cut off. |
| 2. What choices do you have for your data format? | JSON, XML, CSV, or a database like SQLite. My game uses JSON to save progress. | New **Save file** button: export the progress to a `.json` file and import it again. |
| 3. Why would you choose one over the other? | JSON is small, easy to read, and works directly with JavaScript. XML is longer, CSV can't nest data well, and a database is too much for my small game. | The whole save is one short JSON file that a person can read. See the [example](capsid-lockdown/README.md#progress-file-json). |

### Before and After (Phone Size)

| Before (v0.1) | After (v0.2) |
| --- | --- |
| ![Before: small grey text, names cut off](capsid-lockdown/docs/week9-phone-before.jpg) | ![After: bigger and lighter text, full names](capsid-lockdown/docs/week9-phone-after.jpg) |

### See It in One Minute

1. Open the [game](https://zyun20041026.github.io/Senior-Capstone-Project/Alex-202384014054/capsid-lockdown/).
2. Click **Save file** at the top, then **Export**. You get a `.json` file.
3. Open that file in any text editor to see the format.
4. Click **Import** and choose the file. A broken file is refused with a
   reason, and the progress stays as it was.

### Who Did What

| Me (Alex) | Claude Code (Claude Opus 5.6) |
| --- | --- |
| Brought the three questions from class and asked for short, simple answers. | Helped me write the answers. |
| Chose what to build this week: both the UI changes and the JSON save file. | Suggested these two parts, then wrote the code and the tests. |
| Asked for this page to say what I said and to be clear and easy to read. | Wrote this page and checked the game at computer and phone size. |

## Project Idea

Capsid Lockdown is a puzzle game in the browser: Minesweeper played on the
outer shell (the capsid) of a virus. There are twelve real kinds of virus,
from norovirus to herpes simplex virus, and each shell is made of 32 to 144
protein blocks. A few blocks are resistant to the drug; those are the mines.
The player locks the normal proteins, reads the numbers and flags the
resistant ones.

Every level can be solved by logic alone. A solver in the code proves this
for each layout, and the hints use the same solver to explain each step.

There is also an experimental real-time mode, "Hold the Cell Cluster",
where the player is the immune system and defends 32 cells against three
waves of norovirus.

Full rules, controls and file list: [capsid-lockdown/README.md](capsid-lockdown/README.md).

## How to Run It

**Play online** (nothing to download):
<https://zyun20041026.github.io/Senior-Capstone-Project/Alex-202384014054/capsid-lockdown/>

**After downloading:** on the GitHub page of the repository, click
**Code → Download ZIP** and unzip it. Open the folder
`Alex-202384014054/capsid-lockdown/` and double-click `index.html`. Nothing
needs to be installed.

**With the local server** (needs Node.js 22 or newer). From the top folder
of the repository, run:

```bash
node Alex-202384014054/capsid-lockdown/tools/serve.js
```

Then open <http://127.0.0.1:8765/> in Chrome. Stop it with `Ctrl + C`.

**Tests** (also need Node.js). From the top folder of the repository, run:

```bash
node --test Alex-202384014054/capsid-lockdown/tests/*.test.js
```

Chrome is recommended. The game starts in English; the **中文** button
switches to Chinese. More detail, such as using another port:
[capsid-lockdown/README.md](capsid-lockdown/README.md#how-to-run-it).

## What Is in This Folder

| Folder or file | What it is |
| --- | --- |
| `capsid-lockdown/` | my course project (start from `capsid-lockdown/index.html`, see above) |
| `capsid-solid/` | Week 7 homework: a Java version of the game's rules that shows the five SOLID principles (see [capsid-solid/README.md](capsid-solid/README.md)) |
| `capsid-observer/` | Week 8 homework: the Observer design pattern in Java, using the game's rules (see [capsid-observer/README.md](capsid-observer/README.md)) |
| `AI_USE.md` | which AI tools and models I used, and for what |
| `python/task_tracker.py` | Week 2 practice: a small Course Task Tracker in Python, v0.1 |
| `html/Alex.html` | Week 2 practice: a short page about me and my project |

## How the Game Is Built

```mermaid
flowchart LR
    V[viruses.js<br>12 viruses] --> B[boards.js<br>cut each shell into blocks]
    B --> GEN[tools/generate.js<br>+ solver in rules.js]
    GEN --> L[levels.js<br>60 proven layouts]
    L --> G[game.js<br>screens, input, hints]
    G <--> S[save.js<br>progress file, JSON]
    G --> R[render.js<br>WebGL + Canvas]
    G --> A[audio.js<br>Web Audio]
```

## Progress Log

* **Nov 4, 2026 (Week 2):** Set up the project folder and wrote a README in
  class. Wrote a first Python version of a Course Task Tracker.
* **Nov 5, 2026 (Week 3):** Switched my project to a Wet Lab Sandbox, a
  3D lab game copied from an earlier personal project, with the cancer and
  drug content removed. Added my name and student ID to every file I own.
* **Nov 10, 2026 (Week 4):** Small cleanup of text left over from the
  cancer-drug game in the wet lab sandbox.
* **Nov 17, 2026:** Switched my course project from the wet lab sandbox to
  Capsid Lockdown, a puzzle game I made earlier with AI: Minesweeper played
  on the shells of twelve real kinds of virus. The wet lab sandbox is gone
  from the folder but is still in the Git history.

  The teacher reviewed my repository in class and pointed out several
  problems. What I changed for each one:
  - **AI use was not stated clearly.** Wrote `AI_USE.md`. It names the tool
    (Claude Code) and the models (Claude Fable 5.2 and Claude Opus 5.5),
    what each one did, and what I did myself. Commits made with AI end with
    a `Co-Authored-By: Claude` line.
  - **No "how to run" instructions in the project folder.** The wet lab
    folder had no README of its own. `capsid-lockdown/README.md` now
    explains how to start the game (`node tools/serve.js`), how to play, the
    controls, the twelve viruses, the files and how to run the tests.
  - **File names should say what the program is.** Renamed
    `python/Alex.py` to `python/task_tracker.py`. The game folder is named
    `capsid-lockdown`, after the game.
  - **No version number.** Marked the game and the task tracker as v0.1.
  - **Credit for other people's work.** Added `CREDITS.md`: the Minesweeper
    rules, the visual style taken from a video on Anthropic's Claude
    YouTube channel (no images from the video are in the repository), and
    the textbook shapes of the viruses. No third-party code, images or
    sounds are used.
  - **Name and student ID in every file.** Added `Alex 202384014054` as a
    comment at the top of every code, style, test and tool file, including
    the file that the level generator writes.

  The teacher reads English, but the game was only in Chinese, so I also
  added an English / Chinese switch. The game starts in English; the
  **中文** button (or `?lang=zh` in the address) switches to Chinese, and
  the choice is saved. All screens, hints, the tutorial, the virus dossiers
  and the duel mode have English text.

  Checked: all 52 automated tests pass (6 of them are new, for the language
  switch), every one of the 60 levels can still be solved by logic alone,
  and I went through the main game and the duel mode in the browser in both
  languages. Known issue: in English on a small phone screen, the bottom
  button bar is wider than the screen and scrolls sideways.
* **Nov 24, 2026:** Made the game easier to start for someone who gets it
  from GitHub:
  - The game is now online with GitHub Pages:
    <https://zyun20041026.github.io/Senior-Capstone-Project/Alex-202384014054/capsid-lockdown/>
  - Both README files now explain three ways to start it: the online link,
    Download ZIP and double-click `index.html` (no install), and the local
    server. The server and test commands now work from the top folder of
    the repository, so there is no `cd` step to get wrong.
  - `tools/serve.js` now prints the address to open and how to stop it,
    says what to do when port 8765 is already in use, and accepts another
    port number (`node tools/serve.js 9000`). It also no longer crashes on a
    broken address, and it only serves files inside the game folder.
* **Dec 8, 2026:** Checked the game on a phone-sized screen (375 × 812, in
  the browser's mobile view), in English and Chinese:
  - Found a problem: in English, the button bar at the bottom of a level is
    wider than the screen, so the last buttons (Sound, 中文) were cut off and
    nothing showed that the bar can be scrolled sideways. Chinese fits.
  - Fix: the bar now fades out at the edge that has more buttons behind it,
    so you can see there is more to scroll to (`js/game.js`,
    `css/style.css`). It only shows when the buttons do not fit.
* **Dec 9, 2026:** Homework from the class on OOP and SOLID ("write some
  code in SOLID, push it on GitHub"): added [`capsid-solid/`](capsid-solid/),
  a small Java proof of concept that uses the rules of Capsid Lockdown
  (dose, flag, the numbers, misses):
  - S: each class has one job (`Capsid` = rules, `TextDisplay` = printing,
    `Game` = playing the moves).
  - O: shapes are an interface (`ICapsidShape`); a ring and a grid work
    without any shape code in `Capsid` or `Game`.
  - L: `ShapeCheck` tests the promises every shape must keep; a broken
    "one-way" shape is caught.
  - I: the capsid is split into `ICapsidView` (read) and `ICapsidControl`
    (dose and flag); the display only gets the read part.
  - D: `Game` only knows interfaces; `Main` creates the objects and passes
    them in through the constructor.
  - 9 tests (`java -cp out CapsidTest`), all passing.
* **Dec 14, 2026:** Checked the SOLID homework again and fixed two problems:
  - `Game` used an if/else for the kind of move, which breaks the
    Open/Closed principle. Each move is now its own class (`DoseMove`,
    `FlagMove`) behind the interface `IMove`, so a new move does not change
    `Game`. A new test shows this (10 tests now).
  - One move in the 3 x 3 grid was a guess. The moves are in a better order
    now, and the program shows the total number of resistant proteins, so
    every move after the first one can be worked out.
* **Dec 16, 2026:** Homework SCP8 from the class on design patterns (choose
  a pattern from iluwatar/java-design-patterns and implement it with my own
  example): added [`capsid-observer/`](capsid-observer/), the **Observer**
  pattern in Java:
  - The subject is a capsid. When a protein is dosed, it sends an event
    (locked, miss, cleared, lost) to every observer on its list.
  - Three observers: `ScoreBoard`, `SoundEffects` and `MissAlarm`. The
    capsid only knows their interface, `ICapsidObserver`.
  - The demo removes the sound observer halfway, like turning the sound off.
  - The README compares my classes with the iluwatar example (`Weather`,
    `Orcs`, `Hobbits`) and notes what I learned, such as why the capsid
    goes through a copy of the observer list.
  - 10 tests (`java -cp out CapsidObserverTest`), all passing.
  - I did not use Strategy for this homework, because `capsid-solid/`
    already uses it (`IMove`, `ICapsidShape`).
* **Dec 23, 2026 (Week 9):** Version v0.2, from the class on UI, API and data
  formats. The short version is in [This Week](#this-week-week-9-dec-23-2026).
  - **Easier to read:** no menu text is smaller than 12 px, and its colours have
    a contrast of at least 4.5 : 1 (the WCAG AA level for normal text).
  - **Full names:** long virus names go on to a second line. Before, a phone
    showed "01 No...".
  - **Layout fixes:** the virus list could break in a window about 900 px wide,
    and the hint box covered part of the legend. Both are fixed. The buttons
    of a long card now stay in view.
  - **JSON progress file:** export and import, in the new file `js/save.js`.
    It has three functions with a clear input and output, and does not touch
    the screen, so it can be tested alone.
  - 12 new tests (64 in total), all passing.
