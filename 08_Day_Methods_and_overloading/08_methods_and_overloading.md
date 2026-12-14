<div align="center">
  <h1>30 Days Of Java: Day 8 - Methods, Overloading & Scope</h1>
  <sub>Breaking programs into reusable functions, overloading method signatures, understanding scope, and building a Banking Program.</sub>
</div>

[<< Day 7](../07_Day_Loops/07_loops.md) | [Day 9 >>](../09_Day_Arrays/09_arrays.md)

- [📘 Day 8](#-day-8)
  - [Defining and Calling Methods](#defining-and-calling-methods)
  - [Parameters and Return Values](#parameters-and-return-values)
  - [Method Overloading](#method-overloading)
  - [Variable Scope (`LOCAL` vs `CLASS`)](#variable-scope-local-vs-class)
  - [Recursion Basics](#recursion-basics)
  - [Project: Console Banking Program](#project-console-banking-program)
  - [💻 Exercises - Day 8](#-exercises---day-8)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 8

## Defining and Calling Methods

A **method** is a reusable block of code that performs a single task. Writing methods avoids duplicating code and makes complex programs (like games!) far easier to read and debug.

```java
static void greetPlayer(String name) {
    System.out.println("Welcome to the arena, " + name + "!");
}
```

Because `main` is `static`, helper methods called directly from `main` inside the same class are also marked `static` (until Day 11 when we create objects).

---

## Parameters and Return Values

Methods can accept input (**parameters**) and send a result back with `return`:

```java
static double calculateArea(double width, double height) {
    return width * height;
}
```

- Use `void` when a method performs an action without returning data.
- Match the return type (`int`, `double`, `String`, `boolean`) to the value returned.

---

## Method Overloading

**Method overloading** means defining multiple methods with the **same name** but **different parameter lists** (different count or types of parameters). Java chooses the right version at compile time:

```java
static int add(int a, int b) {
    return a + b;
}

static int add(int a, int b, int c) {
    return a + b + c;
}

static double add(double a, double b) {
    return a + b;
}
```

---

## Variable Scope (`LOCAL` vs `CLASS`)

- **Local scope:** Variables declared inside a method or loop `{ ... }` only exist inside that block.
- **Class scope:** Variables declared directly inside the `class` body (like `static Scanner scanner` in `BankingProgram.java`) are accessible to all methods in that class. Prefer passing parameters when possible, and use class scope only for shared state.

---

## Recursion Basics

A method can call itself (**recursion**) as long as it has a **base case** that stops the chain:

```java
static int factorial(int n) {
    if (n <= 1) return 1;      // Base case
    return n * factorial(n - 1); // Recursive step
}
```

---

## Project: Console Banking Program

Compile and run [`BankingProgram.java`](./BankingProgram.java):

```shell
cd 08_Day_Methods_and_overloading
javac BankingProgram.java
java BankingProgram
```

---

🌕 Day 8 complete! Modular code is the foundation of clean OOP and game architecture.

## 💻 Exercises - Day 8

### Exercises: Level 1

1. Write a method `static double square(double number)` that returns `number * number` and call it from `main`.
2. Write a `void` method `printBanner(String title)` that wraps any title in a decorative border.

### Exercises: Level 2

1. Overload a `makePizza` method:
   - `makePizza(String size)`
   - `makePizza(String size, String topping1)`
   - `makePizza(String size, String topping1, String topping2)`
2. Write a recursive method `fibonacci(int n)` that returns the `n`-th Fibonacci number and print the first 10 values.

### Exercises: Level 3

1. Write `static boolean isPalindrome(String text)` that cleans spaces/casing and returns `true` if `text` reads the same forwards and backwards.
2. Extend `BankingProgram.java` by adding a **transaction history** summary or a **transfer/interest projection** method using overloaded helpers.

🎉 CONGRATULATIONS ! 🎉

[<< Day 7](../07_Day_Loops/07_loops.md) | [Day 9 >>](../09_Day_Arrays/09_arrays.md)
