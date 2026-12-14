<div align="center">
  <h1>30 Days Of Java: Day 27 - Game Project 3: Snake</h1>
  <sub>Building classic Snake with a <code>Tile</code> grid, <code>ArrayList&lt;Tile&gt;</code> growth, <code>KeyListener</code> steering, and collision detection.</sub>
</div>

[<< Day 26](../26_Day_Tic_tac_toe_game/26_tic_tac_toe_game.md) | [Day 28 >>](../28_Day_Sudoku_game/28_sudoku_game.md)

- [📘 Day 27](#-day-27)
  - [Game Design Overview](#game-design-overview)
  - [How Snake Works Under the Hood](#how-snake-works-under-the-hood)
    - [1. Tile Coordinates & `ArrayList<Tile>`](#1-tile-coordinates--arraylisttile)
    - [2. Shifting Body Segments Backwards](#2-shifting-body-segments-backwards)
    - [3. Preventing Instant 180° Self-Collision](#3-preventing-instant-180-self-collision)
    - [4. Safe Food Placement](#4-safe-food-placement)
  - [Running the Game](#running-the-game)
  - [💻 Exercises - Day 27](#-exercises---day-27)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 27

## Game Design Overview

Today's project in [`../games/snake/`](../games/snake) brings together `ArrayList` (Day 16), `Graphics2D` (Day 22), `Timer` (Day 23), and `KeyListener` (Day 24):

- Steer with **Arrow Keys** or **WASD** across a `24 x 24` tile grid (`25px` per tile).
- Eating red food grows your green snake body and increments your score.
- Hitting any wall or your own body triggers **Game Over**—press **`R`** or **`SPACE`** to restart immediately.

---

## How Snake Works Under the Hood

### 1. Tile Coordinates & `ArrayList<Tile>`

Instead of storing raw pixel coordinates `(125, 250)`, each `Tile` stores **grid coordinates** `(5, 10)` and multiplies by `tileSize` (`25`) when drawing. That keeps movement, food spawning, and collision exact to the grid!

### 2. Shifting Body Segments Backwards

Every `100ms` tick, we move the snake **from tail to head**:

```java
for (int i = snakeBody.size() - 1; i >= 0; i--) {
    Tile part = snakeBody.get(i);
    if (i == 0) {
        part.x = snakeHead.x;
        part.y = snakeHead.y;
    } else {
        Tile prev = snakeBody.get(i - 1);
        part.x = prev.x;
        part.y = prev.y;
    }
}
```

If you looped forwards from `0` to `size - 1`, every segment would overwrite the next and collapse onto one tile!

### 3. Preventing Instant 180° Self-Collision

When moving right (`velocityX == 1`), pressing Left is ignored (`&& velocityX != 1`). We also guard with `directionChangedThisTick` so tapping `UP` then `LEFT` quickly within one `100ms` tick can't trick the snake into reversing onto itself.

### 4. Safe Food Placement

`placeFood()` loops until it picks a random `(fx, fy)` tile that is not occupied by `snakeHead` or any `Tile` in `snakeBody`.

---

## Running the Game

```shell
cd games/snake
javac *.java
java App
```

Files:
- [`games/snake/App.java`](../games/snake/App.java)
- [`games/snake/SnakeGame.java`](../games/snake/SnakeGame.java)

---

🌕 Day 27 complete! Next up: logic puzzles and nested 3×3 borders with **Sudoku**.

## 💻 Exercises - Day 27

### Exercises: Level 1

1. Make Snake faster by changing the `Timer` delay from `100` to `75` milliseconds, or slower (`130ms`).
2. Draw two small eyes on `snakeHead` pointing in the current `(velocityX, velocityY)` direction.

### Exercises: Level 2

1. **Wrap-Around Walls Mode:** Instead of `gameOver = true` on wall hits, wrap `snakeHead.x` and `snakeHead.y` to the opposite edge (`< 0` → `maxCols - 1`).
2. **Speed Ramp:** Reduce the timer delay slightly every 5 apples eaten using `gameLoop.setDelay(...)`.

### Exercises: Level 3

1. Add a **Golden Bonus Apple** that spawns for 5 seconds every 50 points and awards `+3` segments.
2. Add a **Pause** toggle when pressing `P` that stops/starts `gameLoop` and draws `"PAUSED"` centered on screen.

🎉 CONGRATULATIONS ! 🎉

[<< Day 26](../26_Day_Tic_tac_toe_game/26_tic_tac_toe_game.md) | [Day 28 >>](../28_Day_Sudoku_game/28_sudoku_game.md)
