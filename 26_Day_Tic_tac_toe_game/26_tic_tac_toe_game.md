<div align="center">
  <h1>30 Days Of Java: Day 26 - Game Project 2: Tic-Tac-Toe</h1>
  <sub>Applying Day 10's 2D arrays to a playable Swing Tic-Tac-Toe game with win detection, highlighting, and score tracking.</sub>
</div>

[<< Day 25](../25_Day_Whac_a_mole_game/25_whac_a_mole_game.md) | [Day 27 >>](../27_Day_Snake_game/27_snake_game.md)

- [📘 Day 26](#-day-26)
  - [Game Design Overview](#game-design-overview)
  - [How 2D Array Win Checking Works](#how-2d-array-win-checking-works)
    - [1. `JButton[3][3]` Board Representation](#1-jbutton33-board-representation)
    - [2. Checking Rows, Columns, and Both Diagonals](#2-checking-rows-columns-and-both-diagonals)
    - [3. Detecting a Tie](#3-detecting-a-tie)
  - [Running the Game](#running-the-game)
  - [💻 Exercises - Day 26](#-exercises---day-26)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 26

## Game Design Overview

In [`../games/tic_tac_toe/`](../games/tic_tac_toe), two players take turns placing `X` and `O` on a 3×3 grid:

- Empty tiles accept the active player's mark; already-occupied tiles ignore clicks.
- Winning lines highlight in green, ties turn orange, and the header tracks `X` and `O` win counts across rounds.
- Clicking **New Round** resets the board without losing the session score.

---

## How 2D Array Win Checking Works

### 1. `JButton[3][3]` Board Representation

Unlike Whac-A-Mole's 1D `JButton[9]` array, Tic-Tac-Toe stores buttons in a **2D array** `board[row][col]` so checking rows, columns, and diagonals maps directly to grid math.

### 2. Checking Rows, Columns, and Both Diagonals

After each move, `checkWinner()` checks 8 possible winning lines:
- **3 Horizontal rows:** `board[r][0]`, `board[r][1]`, `board[r][2]` for `r = 0..2`
- **3 Vertical columns:** `board[0][c]`, `board[1][c]`, `board[2][c]` for `c = 0..2`
- **Main diagonal:** `board[0][0]`, `board[1][1]`, `board[2][2]`
- **Anti-diagonal:** `board[0][2]`, `board[1][1]`, `board[2][0]`

Always ensure the first cell is **non-empty** (`!a.getText().isEmpty()`), otherwise three blank tiles would falsely count as a win!

### 3. Detecting a Tie

Instead of scanning the whole board again, we increment `int turns` on every valid move. If `turns == 9` and no winner was found, the match is a tie.

---

## Running the Game

```shell
cd games/tic_tac_toe
javac *.java
java App
```

Files:
- [`games/tic_tac_toe/App.java`](../games/tic_tac_toe/App.java)
- [`games/tic_tac_toe/TicTacToe.java`](../games/tic_tac_toe/TicTacToe.java)

---

🌕 Day 26 complete! Next up: real-time arcade movement with **Snake** using `ArrayList`.

## 💻 Exercises - Day 26

### Exercises: Level 1

1. Alternate who starts each new round (`X` starts odd rounds, `O` starts even rounds).
2. Add a **"Reset Scores"** button next to **"New Round"** that resets both `xWins` and `oWins` to `0`.

### Exercises: Level 2

1. **Single-Player vs. Random CPU:** Add a mode toggle where `O` automatically picks a random empty tile 400ms after `X` plays (using a one-shot Swing `Timer` with `timer.setRepeats(false)`).
2. Customize the board to `4 x 4` (requiring 4 in a row to win) by generalizing the loops with a `BOARD_SIZE` constant.

### Exercises: Level 3

1. Implement an **Unbeatable Minimax AI** opponent for `O` using recursion so the computer blocks forks and always wins or draws!

🎉 CONGRATULATIONS ! 🎉

[<< Day 25](../25_Day_Whac_a_mole_game/25_whac_a_mole_game.md) | [Day 27 >>](../27_Day_Snake_game/27_snake_game.md)
