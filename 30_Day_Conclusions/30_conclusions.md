<div align="center">
  <h1>30 Days Of Java: Day 30 - Conclusions & Next Steps</h1>
  <sub>Reviewing your 30-day milestone, packaging runnable JAR files, and planning your next Java projects.</sub>
</div>

[<< Day 29](../29_Day_Pac_man_game/29_pac_man_game.md) | [Back to Day 1 >>](../README.md)

- [📘 Day 30](#-day-30)
  - [Congratulations on Finishing 30 Days Of Java!](#congratulations-on-finishing-30-days-of-java)
  - [What You Built Across 30 Days](#what-you-built-across-30-days)
  - [Packaging Any Game as a Runnable `.jar`](#packaging-any-game-as-a-runnable-jar)
  - [Where to Go Next](#where-to-go-next)
  - [💻 Exercises - Day 30](#-exercises---day-30)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 30

## Congratulations on Finishing 30 Days Of Java!

Over the past 30 days, you progressed from installing the JDK and printing `"Hello, 30 Days of Java!"` to designing object-oriented systems, reading files, handling threads, and shipping **five playable 2D desktop games**.

---

## What You Built Across 30 Days

- **Days 1–10 (Core Java & Console Apps):** Variables, `Scanner`, `Math`, `Random`, `String`, `printf`, enhanced `switch`, loops, methods, 1D/2D arrays — **Mad Libs**, **Shopping Cart**, **Compound Interest Calculator**, **Console Calculator**, **Number Guessing Game**, **Banking Program**, **Dice Roller**, and **Quiz Game**.
- **Days 11–20 (OOP, Collections & System APIs):** Classes, constructors, `static`, encapsulation, inheritance, `abstract` classes, interfaces, polymorphism, `ArrayList`, `HashMap`, `enum`, exceptions, File I/O, and `Thread`/`java.time` — **Rock Paper Scissors**, **Slot Machine**, **Hangman Word Loader**, and **Alarm Clock**.
- **Days 21–30 (AWT/Swing GUI & 2D Games):** `JFrame`, `JPanel`, `Graphics2D`, Swing `Timer`, `KeyListener`, `MouseAdapter`, AABB collision, and five playable games in [`../games/`](../games): **Whac-A-Mole**, **Tic-Tac-Toe**, **Snake**, **Sudoku**, and **Pac-Man**.

---

## Packaging Any Game as a Runnable `.jar`

You can bundle any compiled game (for example, Snake or Pac-Man) into a double-clickable **JAR (Java Archive)** using the JDK's `jar` tool:

```shell
cd games/snake
javac *.java
jar --create --file SnakeGame.jar --main-class App *.class
java -jar SnakeGame.jar
```

Share `SnakeGame.jar` with anyone who has Java installed and they can play immediately!

---

## Where to Go Next

1. **Build Tools & Testing:** Learn **Maven** or **Gradle** for dependency management and **JUnit 5** for automated unit testing.
2. **More Java 2D Games:** Try building **Flappy Bird**, **Chrome Dino Run**, **Space Invaders**, **Blackjack**, and **Minesweeper** using the exact same `JPanel` + `Timer` + `KeyListener` / `MouseAdapter` architecture.
3. **Modern Game & Desktop Frameworks:** Explore **JavaFX** (modern hardware-accelerated UI) or **LibGDX** (cross-platform 2D/3D Java game engine).
4. **Backend & Enterprise Java:** Apply your OOP, `HashMap`, and exception-handling skills to **Spring Boot** REST APIs and SQL databases (JDBC / JPA).

---

🌕 You made it to Day 30! Keep building, keep shipping, and showcase your games on GitHub.

## 💻 Exercises - Day 30

### Exercises: Level 1

1. Package one of your five games (`whac_a_mole`, `tic_tac_toe`, `snake`, `sudoku`, or `pac_man`) into a runnable `.jar` file and launch it with `java -jar`.
2. Add screenshots or GIFs of your running games to a personal showcase section in `README.md`.

### Exercises: Level 2

1. **Arcade Launcher Menu:** Build a single `ArcadeLauncher.java` Swing window with 5 styled `JButton` cards that launch Whac-A-Mole, Tic-Tac-Toe, Snake, Sudoku, or Pac-Man from one unified hub!
2. Add a `.wav` sound-effect helper (using Day 20's `javax.sound.sampled.Clip`) to play a chime when scoring in Snake or Pac-Man.

### Exercises: Level 3

1. **New Game Capstone:** Design and build a brand-new Swing game from scratch—choose **Flappy Bird**, **Space Invaders**, or **Minesweeper**—complete with custom `Graphics2D` art, score tracking, and instant restart.

🎉 CONGRATULATIONS ON COMPLETING 30 DAYS OF JAVA ! 🎉

[<< Day 29](../29_Day_Pac_man_game/29_pac_man_game.md) | [Back to Day 1 >>](../README.md)
