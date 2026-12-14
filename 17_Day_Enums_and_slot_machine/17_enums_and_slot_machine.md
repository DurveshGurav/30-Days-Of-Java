<div align="center">
  <h1>30 Days Of Java: Day 17 - Enums & Game States</h1>
  <sub>Replacing fragile magic strings with type-safe <code>enum</code> constants and building a Slot Machine game.</sub>
</div>

[<< Day 16](../16_Day_Wrapper_classes_and_collections/16_wrapper_classes_and_collections.md) | [Day 18 >>](../18_Day_Exception_handling/18_exception_handling.md)

- [📘 Day 17](#-day-17)
  - [Why Use `enum`?](#why-use-enum)
  - [Defining and Switching on Enums](#defining-and-switching-on-enums)
  - [Rich Enums (Fields, Constructors & Methods)](#rich-enums-fields-constructors--methods)
  - [Project: Slot Machine](#project-slot-machine)
  - [💻 Exercises - Day 17](#-exercises---day-17)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 17

## Why Use `enum`?

Suppose a game tracks its current state or player direction. Using strings like `"PLAYING"` or `"plaiyng"` invites typos that the compiler cannot catch. An **`enum` (enumeration)** defines a fixed, type-safe set of named constants:

```java
enum GameState {
    MENU, PLAYING, PAUSED, GAME_OVER
}
```

You compare enum values safely using `==` and get autocomplete + compile-time checking everywhere.

---

## Defining and Switching on Enums

Enums pair cleanly with enhanced `switch`:

```java
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

Day today = Day.SATURDAY;
String kind = switch (today) {
    case SATURDAY, SUNDAY -> "Weekend";
    default -> "Weekday";
};
```

Useful built-in enum methods:
- `Day.values()` returns an array of all constants.
- `Day.valueOf("MONDAY")` converts a string into the matching constant.

---

## Rich Enums (Fields, Constructors & Methods)

In Java, enums are full classes—each constant can hold data and methods (note that enum constructors are implicitly `private`):

```java
enum Difficulty {
    EASY(10), MEDIUM(7), HARD(5);

    private final int maxAttempts;
    Difficulty(int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }
    public int getMaxAttempts() { return maxAttempts; }
}
```

---

## Project: Slot Machine

Compile and run [`SlotMachine.java`](./SlotMachine.java):

```shell
cd 17_Day_Enums_and_slot_machine
javac SlotMachine.java
java SlotMachine
```

*(If your Windows terminal shows `?` instead of emojis, run `chcp 65001` in PowerShell/CMD first or swap the icons to `"7"`, `"BAR"`, `"A"`, `"K"`, `"J"`.)*

---

🌕 Day 17 complete! Enums make game states, directions, and directions in Pac-Man/Snake crystal clear.

## 💻 Exercises - Day 17

### Exercises: Level 1

1. Define an `enum Direction { UP, DOWN, LEFT, RIGHT }` and write a `switch` that prints `(dx, dy)` velocity changes for each direction.
2. Loop over `Direction.values()` and print each direction with its `.ordinal()` index.

### Exercises: Level 2

1. Create a `TrafficLight` enum (`RED`, `YELLOW`, `GREEN`) with a `durationSeconds` field and `getNextLight()` method (`RED -> GREEN -> YELLOW -> RED`).
2. Create a `Planet` enum with `mass` and `radius` fields and a `surfaceGravity()` method.

### Exercises: Level 3

1. Refactor a state machine using `enum GameState { TITLE, RUNNING, PAUSED, GAME_OVER }` that handles `"start"`, `"pause"`, `"resume"`, `"quit"` commands from `Scanner`.
2. Add a **"Free Spin"** bonus symbol to `SlotMachine.java` that refunds the player's bet or awards an extra spin without deducting balance.

🎉 CONGRATULATIONS ! 🎉

[<< Day 16](../16_Day_Wrapper_classes_and_collections/16_wrapper_classes_and_collections.md) | [Day 18 >>](../18_Day_Exception_handling/18_exception_handling.md)
