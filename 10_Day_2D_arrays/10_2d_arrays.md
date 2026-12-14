<div align="center">
  <h1>30 Days Of Java: Day 10 - 2D Arrays & Grid Logic</h1>
  <sub>Working with matrices, row-and-column traversal for 2D game boards, and building a Console Quiz Game.</sub>
</div>

[<< Day 9](../09_Day_Arrays/09_arrays.md) | [Day 11 >>](../11_Day_Classes_and_objects/11_classes_and_objects.md)

- [📘 Day 10](#-day-10)
  - [What Is a 2D Array?](#what-is-a-2d-array)
  - [Traversing Rows and Columns](#traversing-rows-and-columns)
  - [2D Arrays in Game Development](#2d-arrays-in-game-development)
  - [Project: Console Quiz Game](#project-console-quiz-game)
  - [💻 Exercises - Day 10](#-exercises---day-10)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 10

## What Is a 2D Array?

A **2D array** is an array of arrays—ideal for representing **tables, spreadsheets, matrices, and game boards** (Tic-Tac-Toe, Sudoku, Minesweeper, Pac-Man tile maps).

```java
char[][] telephonePad = {
    {'1', '2', '3'},
    {'4', '5', '6'},
    {'7', '8', '9'},
    {'*', '0', '#'}
};

System.out.println(telephonePad[1][2]); // Row 1, Col 2 -> '6'
```

You can also allocate an empty grid by specifying `new type[rows][cols]`:

```java
char[][] board = new char[3][3];
```

---

## Traversing Rows and Columns

Use nested loops—the outer loop moves across **rows** (`grid.length`), and the inner loop moves across **columns** (`grid[row].length`):

```java
for (int row = 0; row < telephonePad.length; row++) {
    for (int col = 0; col < telephonePad[row].length; col++) {
        System.out.print(telephonePad[row][col] + " ");
    }
    System.out.println();
}
```

Or with nested enhanced `for-each` loops:

```java
for (char[] row : telephonePad) {
    for (char key : row) {
        System.out.print(key + " ");
    }
    System.out.println();
}
```

---

## 2D Arrays in Game Development

Every grid-based game you will build in Days 25–29 maps screen coordinates back to `[row][col]`:

- **Tic-Tac-Toe (Day 26):** `JButton[3][3]` stores the 9 cells and checks rows, columns, and diagonals for 3 in a row.
- **Sudoku (Day 28):** `int[9][9]` checks rows, columns, and 3×3 sub-boxes.
- **Pac-Man (Day 29):** A 2D map converts each tile `(row, col)` to pixel position `(col * tileSize, row * tileSize)`.

Notice the coordinate convention:
- `row` corresponds to the **Y axis** (vertical).
- `col` corresponds to the **X axis** (horizontal).

---

## Project: Console Quiz Game

Compile and run [`QuizGame.java`](./QuizGame.java):

```shell
cd 10_Day_2D_arrays
javac QuizGame.java
java QuizGame
```

---

🌕 Milestone reached—you completed Days 1–10 (Java Foundations & Console Projects)! Next up: Object-Oriented Programming.

## 💻 Exercises - Day 10

### Exercises: Level 1

1. Create a `3 x 3` `char[][]` Tic-Tac-Toe board filled with `'-'`, set `board[1][1] = 'X'`, and print the grid.
2. Create a `2 x 3` `int[][]` matrix and calculate the sum of all 6 elements.

### Exercises: Level 2

1. **Matrix Addition:** Add two `2 x 3` integer matrices `A` and `B` element-by-element into a new matrix `C` and print the result.
2. **Row & Column Sums:** Given a `3 x 4` integer matrix, print the sum of each row and the sum of each column.

### Exercises: Level 3

1. Write a method `boolean hasThreeInARow(char[][] board, char player)` that checks whether `player` (`'X'` or `'O'`) has won on any row, column, or diagonal of a `3 x 3` board.
2. Upgrade `QuizGame.java` so it tracks which question indices the player missed and displays a review summary at the end.

🎉 CONGRATULATIONS ! 🎉

[<< Day 9](../09_Day_Arrays/09_arrays.md) | [Day 11 >>](../11_Day_Classes_and_objects/11_classes_and_objects.md)
