<div align="center">
  <h1>30 Days Of Java: Day 28 - Game Project 4: Sudoku</h1>
  <sub>Building a 9×9 Sudoku puzzle with custom <code>Tile</code> buttons, 3×3 <code>MatteBorder</code> sub-boxes, and solution validation.</sub>
</div>

[<< Day 27](../27_Day_Snake_game/27_snake_game.md) | [Day 29 >>](../29_Day_Pac_man_game/29_pac_man_game.md)

- [📘 Day 28](#-day-28)
  - [Game Design Overview](#game-design-overview)
  - [Key Swing & Data-Structure Patterns](#key-swing--data-structure-patterns)
    - [1. Extending `JButton` into a Coordinate-Aware `Tile`](#1-extending-jbutton-into-a-coordinate-aware-tile)
    - [2. Drawing 3×3 Sub-Grid Borders with Modulo (`% 3`)](#2-drawing-33-sub-grid-borders-with-modulo--3)
    - [3. Puzzle vs. Solution Strings](#3-puzzle-vs-solution-strings)
  - [Running the Game](#running-the-game)
  - [💻 Exercises - Day 28](#-exercises---day-28)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 28

## Game Design Overview

Today's project in [`../games/sudoku/`](../games/sudoku) turns Swing layouts into a clean logic-puzzle UI:

- Select a digit (`1`–`9`) from the bottom palette, then click an empty cell on the 9×9 board.
- Correct placements lock into place and turn soft green; mistakes increment the **Errors** counter.
- Click **`↺`** anytime to reset the board.

---

## Key Swing & Data-Structure Patterns

### 1. Extending `JButton` into a Coordinate-Aware `Tile`

Notice inheritance (Day 13) in action: `Tile extends JButton` adds `final int r` and `final int c`. When clicked, the listener immediately knows `(clicked.r, clicked.c)` without searching all 81 buttons!

### 2. Drawing 3×3 Sub-Grid Borders with Modulo (`% 3`)

To visually group every 3×3 box inside `GridLayout(9, 9)`, we compute border thickness per cell:

```java
int top = (r % 3 == 0) ? 3 : 1;
int left = (c % 3 == 0) ? 3 : 1;
int bottom = (r == 8) ? 3 : 1;
int right = (c == 8) ? 3 : 1;
tile.setBorder(BorderFactory.createMatteBorder(top, left, bottom, right, Color.BLACK));
```

### 3. Puzzle vs. Solution Strings

Storing the board as `String[9]` keeps level definitions compact and easy to read—just like tile maps!

---

## Running the Game

```shell
cd games/sudoku
javac *.java
java App
```

Files:
- [`games/sudoku/App.java`](../games/sudoku/App.java)
- [`games/sudoku/Sudoku.java`](../games/sudoku/Sudoku.java)

---

🌕 Day 28 complete! Tomorrow is the capstone game project: **Pac-Man** with tile maps, collision rollback, and ghost AI.

## 💻 Exercises - Day 28

### Exercises: Level 1

1. Track and display how many cells remain or show a congratulatory dialog (`JOptionPane.showMessageDialog`) when `remainingBlanks == 0`.
2. Add a second puzzle + solution pair and a **"Next Puzzle"** button to switch between puzzles.

### Exercises: Level 2

1. **Row/Column Highlighting:** When a number `N` is selected in the bottom bar, highlight all already-placed `N` tiles on the board in light yellow so players can scan faster.
2. Add a **"Hint"** button that fills one random empty cell from `solution` (limited to 3 hints per game).

### Exercises: Level 3

1. Add a **Backtracking Sudoku Solver** method `boolean solve(int[][] grid)` so the game can validate or auto-solve any custom puzzle loaded from `data/`.

🎉 CONGRATULATIONS ! 🎉

[<< Day 27](../27_Day_Snake_game/27_snake_game.md) | [Day 29 >>](../29_Day_Pac_man_game/29_pac_man_game.md)
