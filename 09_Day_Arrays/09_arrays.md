<div align="center">
  <h1>30 Days Of Java: Day 9 - 1D Arrays & Varargs</h1>
  <sub>Storing fixed-length collections, searching and sorting arrays, accepting variable arguments, and building an ASCII Dice Roller.</sub>
</div>

[<< Day 8](../08_Day_Methods_and_overloading/08_methods_and_overloading.md) | [Day 10 >>](../10_Day_2D_arrays/10_2d_arrays.md)

- [📘 Day 9](#-day-9)
  - [What Is an Array?](#what-is-an-array)
  - [Creating and Traversing Arrays](#creating-and-traversing-arrays)
  - [Reading User Input Into an Array](#reading-user-input-into-an-array)
  - [Searching, Sorting, and `Arrays` Utilities](#searching-sorting-and-arrays-utilities)
  - [Variable Arguments (`varargs`)](#variable-arguments-varargs)
  - [Project: ASCII Dice Roller](#project-ascii-dice-roller)
  - [💻 Exercises - Day 9](#-exercises---day-9)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 9

## What Is an Array?

An **array** stores multiple values of the **same data type** inside a single fixed-length container. Once created, an array's size cannot change (in Day 16 you will learn `ArrayList` for resizable lists).

```java
String[] fruits = {"Apple", "Orange", "Banana"};
System.out.println(fruits[0]);     // "Apple" (0-based index)
System.out.println(fruits.length); // 3
```

---

## Creating and Traversing Arrays

You can either initialize elements directly or allocate a fixed size with `new`:

```java
int[] scores = new int[4]; // [0, 0, 0, 0]
scores[0] = 85;
scores[1] = 92;

// Standard index loop
for (int i = 0; i < scores.length; i++) {
    System.out.println("Index " + i + ": " + scores[i]);
}

// Enhanced for-each loop (read-only traversal)
for (int score : scores) {
    System.out.println(score);
}
```

---

## Reading User Input Into an Array

```java
Scanner scanner = new Scanner(System.in);
System.out.print("How many foods? ");
int size = scanner.nextInt();
scanner.nextLine();

String[] foods = new String[size];
for (int i = 0; i < foods.length; i++) {
    System.out.print("Enter food #" + (i + 1) + ": ");
    foods[i] = scanner.nextLine();
}
```

---

## Searching, Sorting, and `Arrays` Utilities

The `java.util.Arrays` helper class provides sorting, printing, and filling:

```java
import java.util.Arrays;

int[] nums = {42, 7, 19, 3};
Arrays.sort(nums);
System.out.println(Arrays.toString(nums)); // [3, 7, 19, 42]
```

To **search** an unsorted array, loop through elements and compare (`==` for primitives, `.equals()` for `String`).

---

## Variable Arguments (`varargs`)

Adding `...` after a parameter type lets a method accept **any number** of arguments (Java packs them into an array automatically):

```java
static double average(double... numbers) {
    if (numbers.length == 0) return 0.0;
    double sum = 0;
    for (double n : numbers) sum += n;
    return sum / numbers.length;
}
// Call as: average(10, 20, 30) or average(new double[]{10, 20})
```

---

## Project: ASCII Dice Roller

Compile and run [`DiceRoller.java`](./DiceRoller.java):

```shell
cd 09_Day_Arrays
javac DiceRoller.java
java DiceRoller
```

---

🌕 Day 9 complete! Arrays are essential for inventories, scores, and tile grids.

## 💻 Exercises - Day 9

### Exercises: Level 1

1. Create an array of 5 floating-point prices, print them using a `for-each` loop, and calculate their sum.
2. Search an array of `String[] games = {"Snake", "Tetris", "Pac-Man", "Sudoku"}` for a game name entered by the user and print its index (or `"Not found"`).

### Exercises: Level 2

1. Find the **maximum** and **minimum** values in an integer array without using `Arrays.sort()`.
2. Reverse an array **in place** by swapping elements from the start and end toward the middle.
3. Write a `varargs` method `static int maxOf(int... values)` that returns the largest argument passed.

### Exercises: Level 3

1. Write a method `isSorted(int[] arr)` that returns `true` if an array is sorted in ascending order.
2. Enhance `DiceRoller.java` to detect special outcomes (e.g., **"Yahtzee / All Matching!"** when all rolled dice have the same face) and track wins across multiple rolls.

🎉 CONGRATULATIONS ! 🎉

[<< Day 8](../08_Day_Methods_and_overloading/08_methods_and_overloading.md) | [Day 10 >>](../10_Day_2D_arrays/10_2d_arrays.md)
