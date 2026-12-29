<div align="center">

![30 Days of Java — From Hello World to Playable 2D Games](./assets/banner.svg)

# ☕ 30 Days Of Java

### From `HelloWorld` to five playable 2D games — one day, one topic, one project at a time.

[![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Days](https://img.shields.io/badge/Completed-30%2F30_Days-success?style=for-the-badge)](#-the-30-day-roadmap)
[![Games](https://img.shields.io/badge/Playable_Games-5-success?style=for-the-badge)](#-the-five-games)
[![Stars](https://img.shields.io/github/stars/DurveshGurav/30-Days-Of-Java?style=for-the-badge)](https://github.com/DurveshGurav/30-Days-Of-Java/stargazers)

**[Start Day 1](#-day-1)** · **[See the roadmap](#-the-30-day-roadmap)** · **[Play the games](#-the-five-games)** · **[Setup](#️-setup--step-by-step)**

</div>

---

## ✨ What is this?

**30 Days Of Java** is a step-by-step learning challenge that takes you from installing the JDK and writing your first line of Java, through OOP, collections and file I/O, all the way to building **five complete, playable 2D desktop games** with Java AWT/Swing.

No prior Java needed. **Status: all 30 days are completed in this repo** — every day below has its lesson and runnable code checked in (Days 25–29 game code lives in [`games/`](./games), Day 1 lesson is at the bottom of this README).

| 🧱 Foundations | 🧩 OOP & Beyond | 🎮 Games |
|---|---|---|
| Variables, input, loops, methods, arrays | Classes, inheritance, interfaces, collections, files, threads | Swing windows, game loops, collision, 5 playable games |
| Days 1–10 | Days 11–20 | Days 21–30 |

![30-day roadmap: Foundations, OOP & Collections, Swing Games](./assets/roadmap.svg)


## 📌 Contents

- [What is this?](#-what-is-this)
- [The five games](#-the-five-games)
- [Setup](#️-setup--step-by-step)
- [Topics covered](#-topics-covered)
- [The 30-day roadmap](#️-the-30-day-roadmap)
- [Learning outcomes](#-learning-outcomes)
- [Progress tracker](#-progress-tracker)
- [Day 1 lesson](#-day-1)

## 👤 Who is this for?

- **Complete beginners** who want a clear daily path instead of random tutorials
- **Students** preparing for practicals, viva, or placements who need core Java solid
- **Self-learners** who learn best by building small projects every day

**Prerequisites:** a computer, JDK 17 or newer, and about 30–60 minutes a day. No prior Java needed.

## 🎮 The five games

By Day 29 you won't just know Java — you'll have built these, from scratch, in plain Java Swing:

![Whac-A-Mole, Tic-Tac-Toe, Snake, Sudoku and Pac-Man](./assets/games-showcase.svg)

| Game | Day | Folder | What you'll learn |
|---|---|---|---|
| 🐹 Whac-A-Mole | 25 | [`games/whac_a_mole`](./games/whac_a_mole) | Timers, mouse events, score & lives |
| ❌ Tic-Tac-Toe | 26 | [`games/tic_tac_toe`](./games/tic_tac_toe) | Buttons, turn logic, win detection |
| 🐍 Snake | 27 | [`games/snake`](./games/snake) | Game loop, keyboard input, grid movement |
| 🔢 Sudoku | 28 | [`games/sudoku`](./games/sudoku) | 2D arrays, validation, puzzle logic |
| 👾 Pac-Man | 29 | [`games/pac_man`](./games/pac_man) | Tile maps, sprites, enemy movement |

## 🛠️ Setup — step by step

### 1. Download Java JDK

Download and install **JDK 17 or newer** (21 LTS recommended):

- **Eclipse Temurin (recommended, free):** https://adoptium.net/temurin/releases/
- **Oracle JDK:** https://www.oracle.com/java/technologies/downloads/

On Windows, tick **“Add to PATH”** and **“Set JAVA_HOME”** if the installer offers them. Then verify in a new terminal:

```bash
javac -version
java -version
```

Both should print a version (for example `javac 21.0.5`). If `javac` is not recognized, see the `JAVA_HOME` / `PATH` steps in the Day 1 lesson below.

### 2. Install VS Code + Java extension

1. Download VS Code: https://code.visualstudio.com/download
2. Open VS Code → **Extensions** (`Ctrl+Shift+X`)
3. Install **Extension Pack for Java** by Microsoft (`vscjava.vscode-java-pack`) — it bundles Language Support, Debugger, Test Runner, Maven and Project Manager for Java
4. Open this repo folder in VS Code: **File → Open Folder → `30-Days-Of-Java`**

IntelliJ IDEA Community Edition also works well: https://www.jetbrains.com/idea/download/

### 3. Compile and run in CMD / terminal

```bash
# Clone the repo
git clone https://github.com/DurveshGurav/30-Days-Of-Java.git
cd 30-Days-Of-Java

# Day 1 example
cd 01_Day_Introduction
javac HelloWorld.java
java HelloWorld
```

For any other day, `cd` into that day's folder, compile the `.java` file with `javac FileName.java`, then run it with `java FileName` (no `.java` extension when running). For a game, for example Snake:

```bash
cd games/snake
javac App.java SnakeGame.java
java App
```

### 4. Compile and run in VS Code

1. Open the day's `.java` file (for example `01_Day_Introduction/HelloWorld.java`)
2. Wait for the Java extension to finish loading (bottom status bar)
3. Click **Run** above the `main` method, or press `F5` to run with the debugger
4. Output appears in the **Terminal / Debug Console** at the bottom; type input there when a program uses `Scanner`

> If VS Code says no JDK was found, press `Ctrl+Shift+P`, run **Java: Configure Java Runtime**, and select your installed JDK 17+.

> 💡 **Tip:** One day at a time. Read the lesson, run every example, do the exercises, then build the project before moving on. Consistency beats speed — 30 small wins compound.

## 📁 Repository layout

```text
30-Days-Of-Java/
├── 01_Day_Introduction/        # Day 1 lives in this README + HelloWorld.java
├── 02_Day_.../  →  30_Day_.../ # One folder per day: lesson (.md) + examples (.java)
├── data/                       # Sample .txt / .csv files for file-I/O lessons
├── games/                      # The 5 complete Swing games (Days 25–29)
└── assets/                     # Images used in this README
```

## 🗺️ The 30-day roadmap

| Day | Status | Topics | Code I wrote |
|------|:------:|---|---|
| 01 | ✅ Done | [Introduction & Setup](./README.md) — **Milestone:** `HelloWorld` | [`HelloWorld.java`](./01_Day_Introduction/HelloWorld.java) |
| 02 | ✅ Done | [Variables & Data Types](./02_Day_Variables_and_data_types/02_variables_and_data_types.md) — Primitive & Reference Types | [`VariablesDemo.java`](./02_Day_Variables_and_data_types/VariablesDemo.java) |
| 03 | ✅ Done | [User Input & Scanner](./03_Day_User_input_and_scanner/03_user_input_and_scanner.md) — **Project:** Mad Libs Game | [`MadLibsGame.java`](./03_Day_User_input_and_scanner/MadLibsGame.java) |
| 04 | ✅ Done | [Operators & Math Class](./04_Day_Operators_and_math/04_operators_and_math.md) — **Project:** Shopping Cart Calculator | [`ShoppingCartCalculator.java`](./04_Day_Operators_and_math/ShoppingCartCalculator.java) |
| 05 | ✅ Done | [Strings & printf Formatting](./05_Day_Strings_and_printf/05_strings_and_printf.md) — **Project:** Compound Interest Calculator | [`CompoundInterestCalculator.java`](./05_Day_Strings_and_printf/CompoundInterestCalculator.java) |
| 06 | ✅ Done | [Conditionals & Enhanced Switches](./06_Day_Conditionals_and_switches/06_conditionals_and_switches.md) — **Project:** Console Calculator | [`ConsoleCalculator.java`](./06_Day_Conditionals_and_switches/ConsoleCalculator.java) |
| 07 | ✅ Done | [Loops (`while`, `do-while`, `for`)](./07_Day_Loops/07_loops.md) — **Project:** Number Guessing Game | [`NumberGuessingGame.java`](./07_Day_Loops/NumberGuessingGame.java) |
| 08 | ✅ Done | [Methods, Overloading & Scope](./08_Day_Methods_and_overloading/08_methods_and_overloading.md) — **Project:** Banking Program | [`BankingProgram.java`](./08_Day_Methods_and_overloading/BankingProgram.java) |
| 09 | ✅ Done | [1D Arrays & Varargs](./09_Day_Arrays/09_arrays.md) — **Project:** ASCII Dice Roller | [`DiceRoller.java`](./09_Day_Arrays/DiceRoller.java) |
| 10 | ✅ Done | [2D Arrays & Grid Logic](./10_Day_2D_arrays/10_2d_arrays.md) — **Project:** Console Quiz Game | [`QuizGame.java`](./10_Day_2D_arrays/QuizGame.java) |
| 11 | ✅ Done | [Classes, Objects & Constructors](./11_Day_Classes_and_objects/11_classes_and_objects.md) — OOP Foundations | [`CarDemo.java`](./11_Day_Classes_and_objects/CarDemo.java) |
| 12 | ✅ Done | [Static, Packages & Encapsulation](./12_Day_Static_and_encapsulation/12_static_and_encapsulation.md) — Access Control & Getters/Setters | [`BankAccountDemo.java`](./12_Day_Static_and_encapsulation/BankAccountDemo.java) |
| 13 | ✅ Done | [Inheritance & `super`](./13_Day_Inheritance_and_super/13_inheritance_and_super.md) — Method Overriding | [`InheritanceDemo.java`](./13_Day_Inheritance_and_super/InheritanceDemo.java) |
| 14 | ✅ Done | [Abstraction & Interfaces](./14_Day_Abstraction_and_interfaces/14_abstraction_and_interfaces.md) — Contracts & Multiple Capabilities | [`InterfacesDemo.java`](./14_Day_Abstraction_and_interfaces/InterfacesDemo.java) |
| 15 | ✅ Done | [Polymorphism & Composition](./15_Day_Polymorphism_and_composition/15_polymorphism_and_composition.md) — Dynamic Dispatch & Object Design | [`PolymorphismDemo.java`](./15_Day_Polymorphism_and_composition/PolymorphismDemo.java) |
| 16 | ✅ Done | [Wrapper Classes & Collections (`ArrayList`, `HashMap`)](./16_Day_Wrapper_classes_and_collections/16_wrapper_classes_and_collections.md) — **Project:** Rock Paper Scissors | [`RockPaperScissors.java`](./16_Day_Wrapper_classes_and_collections/RockPaperScissors.java) |
| 17 | ✅ Done | [Enums & Game States](./17_Day_Enums_and_slot_machine/17_enums_and_slot_machine.md) — **Project:** Slot Machine | [`SlotMachine.java`](./17_Day_Enums_and_slot_machine/SlotMachine.java) |
| 18 | ✅ Done | [Exception Handling](./18_Day_Exception_handling/18_exception_handling.md) — `try`, `catch`, `finally`, Custom Exceptions | [`ExceptionHandlingDemo.java`](./18_Day_Exception_handling/ExceptionHandlingDemo.java) |
| 19 | ✅ Done | [File I/O (`FileWriter`, `BufferedReader`, NIO)](./19_Day_File_handling/19_file_handling.md) — **Project:** File Manager | [`FileManager.java`](./19_Day_File_handling/FileManager.java) |
| 20 | ✅ Done | [Date/Time, Audio & Threads](./20_Day_Audio_timers_and_threads/20_audio_timers_and_threads.md) — **Project:** Console Alarm Clock | [`AlarmClock.java`](./20_Day_Audio_timers_and_threads/AlarmClock.java) |
| 21 | ✅ Done | [Java Swing Windows (`JFrame` & `JPanel`)](./21_Day_Swing_windows_and_frames/21_swing_windows_and_frames.md) — **Milestone:** First GUI Window | [`FirstWindow.java`](./21_Day_Swing_windows_and_frames/FirstWindow.java) |
| 22 | ✅ Done | [Custom Painting & Sprites (`Graphics2D`)](./22_Day_Custom_painting_and_sprites/22_custom_painting_and_sprites.md) — **Milestone:** Procedural 2D Canvas | [`GraphicsPlayground.java`](./22_Day_Custom_painting_and_sprites/GraphicsPlayground.java) |
| 23 | ✅ Done | [Game Loop & Swing `Timer`](./23_Day_Game_loop_and_timers/23_game_loop_and_timers.md) — **Milestone:** Bouncing Ball Animation | [`BouncingBallLoop.java`](./23_Day_Game_loop_and_timers/BouncingBallLoop.java) |
| 24 | ✅ Done | [Keyboard, Mouse Input & AABB Collision](./24_Day_Keyboard_and_mouse_input/24_keyboard_and_mouse_input.md) — **Milestone:** Interactive Input Arena | [`InputArena.java`](./24_Day_Keyboard_and_mouse_input/InputArena.java) |
| 25 | ✅ Done | [Game Project 1: Whac-A-Mole](./25_Day_Whac_a_mole_game/25_whac_a_mole_game.md) — **Playable Game:** [Whac-A-Mole](./games/whac_a_mole) | [`WhacAMole.java`](./games/whac_a_mole/WhacAMole.java) |
| 26 | ✅ Done | [Game Project 2: Tic-Tac-Toe](./26_Day_Tic_tac_toe_game/26_tic_tac_toe_game.md) — **Playable Game:** [Tic-Tac-Toe](./games/tic_tac_toe) | [`TicTacToe.java`](./games/tic_tac_toe/TicTacToe.java) |
| 27 | ✅ Done | [Game Project 3: Snake](./27_Day_Snake_game/27_snake_game.md) — **Playable Game:** [Snake](./games/snake) | [`SnakeGame.java`](./games/snake/SnakeGame.java) |
| 28 | ✅ Done | [Game Project 4: Sudoku](./28_Day_Sudoku_game/28_sudoku_game.md) — **Playable Game:** [Sudoku](./games/sudoku) | [`Sudoku.java`](./games/sudoku/Sudoku.java) |
| 29 | ✅ Done | [Game Project 5: Pac-Man](./29_Day_Pac_man_game/29_pac_man_game.md) — **Playable Game:** [Pac-Man](./games/pac_man) | [`PacMan.java`](./games/pac_man/PacMan.java) |
| 30 | ✅ Done | [Conclusions & Next Steps](./30_Day_Conclusions/30_conclusions.md) — Packaging JARs, Frameworks & Portfolio | [`30_conclusions.md`](./30_Day_Conclusions/30_conclusions.md) |


<div align="center">

☕☕☕ **HAPPY CODING** ☕☕☕

*If this challenge helps you, consider giving the repo a ⭐ — it helps other learners find it.*

</div>

---

<div align="center">
  <h1>30 Days Of Java: Day 1 - Introduction & Setup</h1>
  <sub>A structured 30-day roadmap from Java fundamentals to console apps and playable AWT/Swing 2D games.</sub>
</div>

[Day 2 >>](./02_Day_Variables_and_data_types/02_variables_and_data_types.md)

- [📘 Day 1](#-day-1)
  - [Welcome & Roadmap](#welcome--roadmap)
  - [How Java Works: JDK, JRE, and JVM](#how-java-works-jdk-jre-and-jvm)
  - [Environment Setup](#environment-setup)
    - [1. Installing the JDK](#1-installing-the-jdk)
    - [2. Setting `JAVA_HOME` and `PATH`](#2-setting-java_home-and-path)
    - [3. Verifying `javac` and `java` in Terminal](#3-verifying-javac-and-java-in-terminal)
    - [4. Setting Up IntelliJ IDEA or VS Code](#4-setting-up-intellij-idea-or-vs-code)
  - [Your First Java Program](#your-first-java-program)
    - [Anatomy of `HelloWorld.java`](#anatomy-of-helloworldjava)
    - [Comments in Java](#comments-in-java)
    - [Compiling and Running](#compiling-and-running)
  - [💻 Exercises - Day 1](#-exercises---day-1)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)


## 🧭 Topics covered

| Area | What you cover | Days |
|---|---|---|
| Core Java | Variables, data types, input, operators, strings, conditionals, loops, methods, arrays | 1–10 |
| Object-oriented programming | Classes, constructors, static, encapsulation, inheritance, abstraction, interfaces, polymorphism, composition | 11–15 |
| Java essentials | Wrapper classes, `ArrayList`, `HashMap`, enums, exceptions, file I/O, date/time, audio, threads | 16–20 |
| GUI & game development | Swing windows, custom painting, sprites, game loops, timers, keyboard/mouse input, collision | 21–24 |
| Playable games | Whac-A-Mole, Tic-Tac-Toe, Snake, Sudoku, Pac-Man | 25–29 |
| Wrap-up | Conclusions and next steps | 30 |

## 🎯 Learning outcomes

By the end of Day 30 you will be able to:

- Write, compile, and run Java programs from the terminal and an IDE
- Use variables, loops, methods, arrays, and strings confidently
- Design classes with encapsulation, inheritance, interfaces, and polymorphism
- Work with collections, handle exceptions, and read/write files
- Build Swing windows with custom painting, input handling, and collision
- Ship five complete, playable 2D games in plain Java

## ✅ Progress tracker

**My progress: 30 / 30 days completed ✅** — all lessons and code are in this repo. Fork it and use the same tracker for your own run:

- [x] Days 1–10 · Foundations — HelloWorld to 2D arrays & quiz game
- [x] Days 11–15 · OOP — classes to polymorphism & composition
- [x] Days 16–20 · Collections, files & threads — Rock Paper Scissors, Slot Machine, File Manager, Alarm Clock
- [x] Days 21–24 · Swing & game basics — first window, painting, game loop, input arena
- [x] Days 25–29 · Five playable games — Whac-A-Mole, Tic-Tac-Toe, Snake, Sudoku, Pac-Man
- [x] Day 30 · Conclusions & next steps

---

# 📘 Day 1

## Welcome & Roadmap

Welcome to **30 Days Of Java**! Whether you are completely new to programming or transitioning from another language like Python, this 30-day challenge guides you from writing your first line of Java in a terminal to building interactive console applications and **five playable 2D desktop games** with Java AWT/Swing.

How the 30 days are structured:

1. **Days 1–10 (Foundations & Console Mini-Projects):** Set up the JDK, master variables, user input, conditionals, loops, methods, and 1D/2D arrays while building Mad Libs, a Shopping Cart, a Compound Interest Calculator, a Console Calculator, a Number Guessing Game, a Banking Program, an ASCII Dice Roller, and a Quiz Game.
2. **Days 11–20 (OOP, Collections & I/O):** Learn classes, constructors, `static`, encapsulation, inheritance, abstraction, interfaces, polymorphism, `ArrayList`, `HashMap`, enums, exception handling, file I/O, and threads while building Rock Paper Scissors, a Slot Machine, a Word Guessing loader, and an Alarm Clock.
3. **Days 21–30 (AWT/Swing GUI & Playable 2D Games):** Build windows, custom `Graphics2D` art, `Timer` game loops, keyboard/mouse controls, and collision detection, culminating in five complete playable games in [`games/`](./games): **Whac-A-Mole**, **Tic-Tac-Toe**, **Snake**, **Sudoku**, and **Pac-Man**.

### Repository Layout

- `01_Day_*` through `30_Day_*`: Daily lessons and standalone `.java` examples.
- `data/`: Sample `.txt` and `.csv` datasets used in file-handling and game exercises.
- `games/`: Complete multi-file Java Swing 2D games built across Days 25–29.

---

## How Java Works: JDK, JRE, and JVM

Before writing code, it helps to understand the three acronyms you will hear everywhere in Java:

- **JVM (Java Virtual Machine):** An abstract virtual computer that executes compiled Java **bytecode** (`.class` files). Because each operating system (Windows, macOS, Linux) has its own JVM implementation, the same compiled `.class` file runs everywhere (*"Write Once, Run Anywhere"*).
- **JRE (Java Runtime Environment):** The JVM plus the core standard libraries (`java.lang`, `java.util`, `javax.swing`, etc.) needed to **run** Java programs.
- **JDK (Java Development Kit):** Everything in the JRE **plus** developer tools like `javac` (the Java compiler), `jar`, and `javadoc`. As a developer, you install the **JDK**.

```text
Your Code (HelloWorld.java)
        │
        ▼   javac HelloWorld.java   (Compiler in JDK)
Bytecode (HelloWorld.class)
        │
        ▼   java HelloWorld         (JVM executes bytecode)
Running Program Output
```

---

## Environment Setup

### 1. Installing the JDK

Install a Long-Term Support (LTS) JDK such as **Java 21** or **Java 17** (everything in this repo works on Java 17+):

- **Option A — Eclipse Temurin (Recommended, free open-source):** Download the installer for Windows, macOS, or Linux from [adoptium.net](https://adoptium.net/).
- **Option B — Oracle JDK:** Download from [oracle.com/java/technologies/downloads](https://www.oracle.com/java/technologies/downloads/).

During installation on Windows, check the option **"Add to PATH"** and **"Set JAVA_HOME variable"** if the installer offers them.

### 2. Setting `JAVA_HOME` and `PATH`

If `java` or `javac` is not recognized in your terminal after installing, configure your environment variables manually:

- **Windows:**
  1. Open **Start** → search **"Edit the system environment variables"** → click **Environment Variables**.
  2. Under *System variables*, click **New**:
     - Variable name: `JAVA_HOME`
     - Variable value: your JDK install folder (for example, `C:\Program Files\Eclipse Adoptium\jdk-21.0.5.11-hotspot`).
  3. Find `Path` in *System variables*, click **Edit** → **New**, and add `%JAVA_HOME%\bin`.
  4. Reopen your terminal so it picks up the new `Path`.
- **macOS / Linux (`~/.zshrc` or `~/.bashrc`):**
  ```bash
  export JAVA_HOME=$(/usr/libexec/java_home) # macOS example
  export PATH="$JAVA_HOME/bin:$PATH"
  ```

### 3. Verifying `javac` and `java` in Terminal

Open PowerShell, Command Prompt, or Terminal and run:

```shell
javac -version
java -version
```

You should see matching version numbers (for example, `javac 21.0.5` and `openjdk version "21.0.5"`).

### 4. Setting Up IntelliJ IDEA or VS Code

- **IntelliJ IDEA Community Edition (Recommended for Java):**
  1. Download and install from [jetbrains.com/idea](https://www.jetbrains.com/idea/download/).
  2. Open this folder (`30-Days-Of-Java`) as a project, or create a new Java project and select your installed JDK under **Project Structure → SDK**.
  3. Click the green **▶ Run** button beside `main` to compile and run any file.
- **Visual Studio Code:**
  1. Install VS Code and add the **Extension Pack for Java** (`vscjava.vscode-java-pack`) from Microsoft.
  2. Open any `.java` file and click **Run** above the `main` method, or use the integrated terminal.

---

## Your First Java Program

Open [`01_Day_Introduction/HelloWorld.java`](./01_Day_Introduction/HelloWorld.java):

```java
/**
 * Day 1: Hello World in Java
 *
 * Compile: javac HelloWorld.java
 * Run:     java HelloWorld
 */
public class HelloWorld {
    public static void main(String[] args) {
        // Print a welcome message to the terminal
        System.out.println("Hello, 30 Days of Java!");
        System.out.println("JDK is set up and ready to build console apps and 2D games.");

        // Single-line comment: ignored by the compiler
        /*
         * Multi-line comment:
         * Great for explaining longer logic or notes.
         */
        System.out.print("Learning Java ");
        System.out.println("step by step!");
    }
}
```

### Anatomy of `HelloWorld.java`

- **`public class HelloWorld`**: Every Java program lives inside a `class`. When a class is marked `public`, **the filename must match the class name exactly** (`HelloWorld.java`), using `PascalCase`.
- **`public static void main(String[] args)`**: The entry point where the JVM starts executing your program:
  - `public`: Accessible by the JVM from outside the class.
  - `static`: Can run without creating an instance of `HelloWorld` first.
  - `void`: Returns nothing.
  - `String[] args`: Command-line arguments passed to your program.
- **`System.out.println(...)`**: Prints text and moves the cursor to a new line (`System.out.print(...)` prints without a newline).
- **Semicolons (`;`) & Braces (`{ }`)**: Every Java statement ends with `;`, and code blocks are wrapped in `{ }`.

### Comments in Java

- `// Single-line comment` — ignored by `javac` until the end of the line.
- `/* Multi-line comment */` — spans multiple lines.
- `/** Javadoc comment */` — used above classes and methods to generate documentation.

### Compiling and Running

From the `01_Day_Introduction` directory:

```shell
cd 01_Day_Introduction
javac HelloWorld.java
java HelloWorld
```

> **Note:** On Java 11+, you can also run a single-file program directly with `java HelloWorld.java`, though learning the `javac` → `java` two-step flow helps you understand bytecode and multi-file projects later.

---

🌕 You have completed Day 1! Your Java environment is ready and you have compiled and run your first program. Now solidify what you learned with the exercises below.

## 💻 Exercises - Day 1

### Exercises: Level 1

1. Run `javac -version` and `java -version` in your terminal and confirm both commands output a valid JDK version.
2. Compile and run `01_Day_Introduction/HelloWorld.java` from the terminal.
3. Create a new file `MyIntro.java` in `01_Day_Introduction/` (remember: the `public class` name must be `MyIntro`) and print your name, your city, and why you are learning Java on three separate lines using `System.out.println`.

### Exercises: Level 2

1. Experiment with `System.out.print` vs. `System.out.println` inside `MyIntro.java` to print a single sentence built from three separate print calls, followed by a newline.
2. Print a simple ASCII box or Java coffee cup banner using `System.out.println` and escape sequences like `\n` (newline) and `\t` (tab).
3. Intentionally introduce a syntax error (such as removing a `;` or misnaming the class vs. filename), run `javac`, and read the compiler error message so you recognize it later. Fix it and recompile.

### Exercises: Level 3

1. Modify `MyIntro.java` to read and print command-line arguments from `String[] args` (hint: check `args.length > 0` or print `args[0]` when you run `java MyIntro Alice`).
2. Add single-line, multi-line, and Javadoc comments to `MyIntro.java`, then run `javadoc MyIntro.java` (in a scratch folder) to see how Java generates HTML documentation from `/** ... */` comments.

🎉 CONGRATULATIONS ! 🎉

[Day 2 >>](./02_Day_Variables_and_data_types/02_variables_and_data_types.md)
