<div align="center">
  <h1>30 Days Of Java: Day 7 - Loops</h1>
  <sub>Repeating actions cleanly with <code>while</code>, <code>do-while</code>, <code>for</code>, nested loops, <code>break</code>, and <code>continue</code>.</sub>
</div>

[<< Day 6](../06_Day_Conditionals_and_switches/06_conditionals_and_switches.md) | [Day 8 >>](../08_Day_Methods_and_overloading/08_methods_and_overloading.md)

- [📘 Day 7](#-day-7)
  - [The `while` Loop](#the-while-loop)
  - [The `do-while` Loop](#the-do-while-loop)
  - [The `for` Loop](#the-for-loop)
  - [`break` and `continue`](#break-and-continue)
  - [Nested Loops (Rows & Columns)](#nested-loops-rows--columns)
  - [Project: Number Guessing Game](#project-number-guessing-game)
  - [💻 Exercises - Day 7](#-exercises---day-7)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 7

## The `while` Loop

A `while` loop repeats a block **as long as** a condition remains `true`. Use it when you do not know ahead of time how many iterations you will need (such as waiting for valid user input or running until a player wins):

```java
int countdown = 5;
while (countdown > 0) {
    System.out.println(countdown);
    countdown--;
}
System.out.println("Liftoff!");
```

> **Watch out for infinite loops:** Make sure something inside the loop updates the condition so it eventually becomes `false`.

---

## The `do-while` Loop

A `do-while` loop runs its body **at least once**, then checks the condition at the end. This is ideal for menus or *"Play again?"* prompts:

```java
do {
    // Runs at least once
} while (playAgain);
```

---

## The `for` Loop

Use a `for` loop when you know the exact count or range ahead of time:

```java
// for (initialization; condition; update)
for (int i = 1; i <= 5; i++) {
    System.out.println("Lap " + i);
}
```

---

## `break` and `continue`

- **`break`** exits the current loop immediately.
- **`continue`** skips the rest of the current iteration and jumps straight to the next cycle.

```java
for (int i = 1; i <= 10; i++) {
    if (i == 3) continue; // Skip 3
    if (i == 8) break;    // Stop before 8
    System.out.print(i + " "); // Prints: 1 2 4 5 6 7
}
```

---

## Nested Loops (Rows & Columns)

Putting one loop inside another lets you print grids, tables, and 2D game boards:

```java
int rows = 3;
int cols = 5;
for (int r = 0; r < rows; r++) {
    for (int c = 0; c < cols; c++) {
        System.out.print("# ");
    }
    System.out.println();
}
```

---

## Project: Number Guessing Game

Compile and run [`NumberGuessingGame.java`](./NumberGuessingGame.java):

```shell
cd 07_Day_Loops
javac NumberGuessingGame.java
java NumberGuessingGame
```

---

🌕 Day 7 complete! Loops are the engine behind every game tick and retry prompt.

## 💻 Exercises - Day 7

### Exercises: Level 1

1. Print all numbers from `1` to `50` using a `for` loop, then print all even numbers from `2` to `50` using `i += 2`.
2. Print the multiplication table for a user-chosen number `n` (`n x 1` through `n x 10`).

### Exercises: Level 2

1. Compute the sum of the first `n` natural numbers using a `while` loop, and the factorial `n!` using a `for` loop.
2. Print a right-angled triangle of `*` characters with user-chosen height `rows` using nested `for` loops.
3. Ask the user repeatedly for positive numbers until they enter `0`, then print the running total and average (using `break` or a sentinel condition).

### Exercises: Level 3

1. **Prime Number Checker:** Read an integer `n > 1` and use a loop up to `Math.sqrt(n)` to determine whether `n` is prime.
2. Upgrade `NumberGuessingGame.java` with **Difficulty Modes** (`Easy: 10 attempts`, `Medium: 7 attempts`, `Hard: 5 attempts`) and track the player's best score across rounds.

🎉 CONGRATULATIONS ! 🎉

[<< Day 6](../06_Day_Conditionals_and_switches/06_conditionals_and_switches.md) | [Day 8 >>](../08_Day_Methods_and_overloading/08_methods_and_overloading.md)
