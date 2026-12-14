<div align="center">
  <h1>30 Days Of Java: Day 29 - Game Project 5: Pac-Man</h1>
  <sub>Capstone 2D arcade game combining ASCII tile maps, <code>HashSet</code> entity pools, AABB wall rollback, tunnel wraparound, and ghost AI.</sub>
</div>

[<< Day 28](../28_Day_Sudoku_game/28_sudoku_game.md) | [Day 30 >>](../30_Day_Conclusions/30_conclusions.md)

- [📘 Day 29](#-day-29)
  - [Capstone Architecture Overview](#capstone-architecture-overview)
  - [Core Mechanics Explained](#core-mechanics-explained)
    - [1. Parsing an ASCII `String[] tileMap`](#1-parsing-an-ascii-string-tilemap)
    - [2. `Block` Entities & `HashSet` Pools](#2-block-entities--hashset-pools)
    - [3. Wall Collision Rollback & Corner Turning](#3-wall-collision-rollback--corner-turning)
    - [4. Ghost AI & Tunnel Wraparound](#4-ghost-ai--tunnel-wraparound)
  - [Running the Game](#running-the-game)
  - [💻 Exercises - Day 29](#-exercises---day-29)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 29

## Capstone Architecture Overview

Your Day 29 capstone in [`../games/pac_man/`](../games/pac_man) brings almost every concept from Days 1–28 into one cohesive arcade game:

- **Controls:** Move with **Arrow Keys** or **WASD**. Press any key after Game Over to restart.
- **Objective:** Clear all pellets across the maze (`+10` each, `+200` level bonus) while dodging 4 wandering ghosts across **3 lives**.

---

## Core Mechanics Explained

### 1. Parsing an ASCII `String[] tileMap`

Instead of hardcoding dozens of `new Block(...)` calls by hand, `loadMap()` reads a visual 21×19 text map:
- `'X'` → Maze wall (`32x32`)
- `' '` → Food pellet (`4x4` centered in tile)
- `'P'` → Pac-Man spawn
- `'b'`, `'o'`, `'p'`, `'r'` → Blue, Orange, Pink, and Red ghosts
- `'O'` → Empty tunnel / spacing

### 2. `Block` Entities & `HashSet` Pools

Walls, pellets, ghosts, and Pac-Man all share the `Block` inner class storing position, dimensions, starting spawn `(startX, startY)`, `direction`, and velocity. Storing entities in `HashSet<Block>` makes adding, iterating, and removing eaten pellets clean and fast.

### 3. Wall Collision Rollback & Corner Turning

Because Pac-Man moves at `tileSize / 4 = 8px` per tick (every 50ms), `32px` tiles align cleanly every 4 ticks. When Pac-Man steps forward into a wall (`collision(pacman, wall)`), we simply undo the step (`x -= velocityX; y -= velocityY;`). Similarly, `updateDirection` tests a turn one step ahead and keeps the previous direction if a wall blocks the turn.

### 4. Ghost AI & Tunnel Wraparound

- **Tunnel wraparound:** Leaving row 9 on the left edge wraps to the right edge (and vice versa).
- **Ghost AI:** Ghosts move continuously, change direction randomly whenever they hit a wall, and occasionally turn at aligned grid intersections (`x % tileSize == 0 && y % tileSize == 0`).

---

## Running the Game

```shell
cd games/pac_man
javac *.java
java App
```

Files:
- [`games/pac_man/App.java`](../games/pac_man/App.java)
- [`games/pac_man/PacMan.java`](../games/pac_man/PacMan.java)

---

🌕 Day 29 complete! You built five playable Java Swing games from scratch. Tomorrow: Day 30 wrap-up, packaging `.jar` files, and your roadmap beyond this challenge.

## 💻 Exercises - Day 29

### Exercises: Level 1

1. Customize the maze walls in `tileMap` (while keeping every row 19 characters long and symmetrical tunnels intact).
2. Display remaining lives as small yellow Pac-Man icons in the top-right corner instead of just text.

### Exercises: Level 2

1. **Power Pellets:** Add `'S'` tiles in the four corners of `tileMap` that turn ghosts blue/scared for 6 seconds (`scaredTimer`), letting Pac-Man eat them for `+200` points and send them back to spawn.
2. **Input Buffering:** Store `char bufferedDirection` when the player presses a key slightly early before a corner, and automatically apply it the instant the turn becomes open!

### Exercises: Level 3

1. Add a **Cherry Bonus** that spawns at Pac-Man's start tile for 8 seconds after 50 pellets are eaten.
2. Save and load a persistent **All-Time High Score** in `pacman_highscore.txt` using `java.nio.file.Files`.

🎉 CONGRATULATIONS ! 🎉

[<< Day 28](../28_Day_Sudoku_game/28_sudoku_game.md) | [Day 30 >>](../30_Day_Conclusions/30_conclusions.md)
