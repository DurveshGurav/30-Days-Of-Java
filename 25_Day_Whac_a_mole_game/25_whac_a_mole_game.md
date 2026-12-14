<div align="center">
  <h1>30 Days Of Java: Day 25 - Game Project 1: Whac-A-Mole</h1>
  <sub>Building a 3×3 GridLayout reaction game with Swing Timers, button icons, hazard logic, and score tracking.</sub>
</div>

[<< Day 24](../24_Day_Keyboard_and_mouse_input/24_keyboard_and_mouse_input.md) | [Day 26 >>](../26_Day_Tic_tac_toe_game/26_tic_tac_toe_game.md)

- [📘 Day 25](#-day-25)
  - [Game Design Overview](#game-design-overview)
  - [Key Architecture & Concepts](#key-architecture--concepts)
    - [1. `GridLayout(3, 3)` Hole Matrix](#1-gridlayout3-3-hole-matrix)
    - [2. Preventing Overlap Between Mole and Hazard](#2-preventing-overlap-between-mole-and-hazard)
    - [3. Multiple Independent Swing `Timer`s](#3-multiple-independent-swing-timers)
    - [4. Procedural `BufferedImage` Icons](#4-procedural-bufferedimage-icons)
  - [Running the Game](#running-the-game)
  - [💻 Exercises - Day 25](#-exercises---day-25)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 25

## Game Design Overview

Today you build your first complete Swing game—**Mario-style Whac-A-Mole**—stored in [`../games/whac_a_mole/`](../games/whac_a_mole):

- Click the **Mole** (`+10` points) before it disappears.
- Avoid clicking the **Piranha Plant**—clicking it triggers an instant **Game Over**.
- Beat your high score within the **30-second countdown**, then click **Restart Game** to play again.

---

## Key Architecture & Concepts

### 1. `GridLayout(3, 3)` Hole Matrix

All 9 tiles are `JButton` instances stored in a `JButton[9]` array and added to a `JPanel` using `new GridLayout(3, 3, 6, 6)`. Marking `tile.setFocusable(false)` keeps the buttons clean without ugly focus outlines.

### 2. Preventing Overlap Between Mole and Hazard

When `setMoleTimer` picks a random tile `0..8`, it checks `if (currPlantTile == tile) return;` so the Mole and Piranha Plant never spawn on the same hole simultaneously.

### 3. Multiple Independent Swing `Timer`s

`WhacAMole.java` coordinates **three** Swing timers on the EDT:
- `setMoleTimer` (`950ms`) moves the mole.
- `setPlantTimer` (`1300ms`) moves the hazard plant.
- `countdownTimer` (`1000ms`) ticks down `timeLeft` from `30` to `0`.

### 4. Procedural `BufferedImage` Icons

Instead of crashing if external PNG images are missing, `createMoleIcon` and `createPlantIcon` draw crisp vector sprites onto a transparent `BufferedImage` wrapped in `ImageIcon`. (You can swap these for `new ImageIcon(getClass().getResource("./mole.png"))` anytime!)

---

## Running the Game

```shell
cd games/whac_a_mole
javac *.java
java App
```

Files:
- [`games/whac_a_mole/App.java`](../games/whac_a_mole/App.java)
- [`games/whac_a_mole/WhacAMole.java`](../games/whac_a_mole/WhacAMole.java)

---

🌕 Day 25 complete! You just built your first playable Java GUI game.

## 💻 Exercises - Day 25

### Exercises: Level 1

1. Change the round duration from `30` seconds to `45` seconds and adjust the mole spawn speed to `750ms`.
2. Change the background/hole colors to a desert or neon theme.

### Exercises: Level 2

1. **Progressive Speed-Up:** Every time `score` increases by `50`, decrease `setMoleTimer.setDelay(...)` by `75ms` (clamped at `350ms` minimum) so the game gets harder as you score higher!
2. Add **two Piranha Plants** instead of one when the player reaches `100` points.

### Exercises: Level 3

1. Add a **Golden Mole** (15% spawn chance) worth `+30` points.
2. Persist the all-time high score to a text file (`whac_highscore.txt`) using Day 19's `Files.writeString` / `Files.readString`.

🎉 CONGRATULATIONS ! 🎉

[<< Day 24](../24_Day_Keyboard_and_mouse_input/24_keyboard_and_mouse_input.md) | [Day 26 >>](../26_Day_Tic_tac_toe_game/26_tic_tac_toe_game.md)
