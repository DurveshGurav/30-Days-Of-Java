<div align="center">
  <h1>30 Days Of Java: Day 2 - Variables & Data Types</h1>
  <sub>Storing numbers, text, characters, and booleans safely with Java's static type system.</sub>
</div>

[<< Day 1](../README.md) | [Day 3 >>](../03_Day_User_input_and_scanner/03_user_input_and_scanner.md)

- [📘 Day 2](#-day-2)
  - [Variables in Java](#variables-in-java)
  - [Primitive vs. Reference Data Types](#primitive-vs-reference-data-types)
    - [The 8 Primitive Types](#the-8-primitive-types)
    - [Reference Types (`String`)](#reference-types-string)
  - [Literals, Constants, and Naming Rules](#literals-constants-and-naming-rules)
  - [Type Casting (Widening & Narrowing)](#type-casting-widening--narrowing)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 2](#-exercises---day-2)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 2

## Variables in Java

A **variable** is a named container in memory that holds a value. Unlike Python or JavaScript, Java is **statically typed**—every variable must declare its data type before you can use it, and the compiler catches type mismatches before your program even runs.

Declaring and initializing a variable follows this pattern:

```java
dataType variableName = value;
```

You can also **declare** first and **assign** later:

```java
int score;      // Declaration
score = 100;    // Assignment
score = 150;    // Reassignment
```

---

## Primitive vs. Reference Data Types

Java splits all data into two categories:

1. **Primitive types** store the actual raw value directly on the stack. There are **8** primitive types built into Java.
2. **Reference types** (like `String`, arrays, and objects you create) store a memory reference pointing to an object on the heap.

### The 8 Primitive Types

| Type | Size | Range / Example | When to Use |
|---|---|---|---|
| `byte` | 1 byte | `-128` to `127` | Raw binary data or tiny integers |
| `short` | 2 bytes | `-32,768` to `32,767` | Memory-constrained integer arrays |
| `int` | 4 bytes | ~`-2.1B` to `2.1B` (`42`) | **Default** choice for whole numbers |
| `long` | 8 bytes | Huge integers (`8_100_000_000L`) | Timestamps, large counts (needs `L`) |
| `float` | 4 bytes | ~6–7 decimal digits (`3.14f`) | Graphics/game coordinates (needs `f`) |
| `double` | 8 bytes | ~15 decimal digits (`19.99`) | **Default** choice for decimals |
| `char` | 2 bytes | Single Unicode character (`'A'`) | Letters, symbols (single quotes) |
| `boolean` | 1 bit* | `true` or `false` | Flags, game-over states, conditions |

### Reference Types (`String`)

`String` starts with a capital `S` because it is a **class**, not a primitive. Strings hold sequences of characters inside **double quotes** (`"..."`):

```java
String playerName = "Mario";
String empty = "";
```

---

## Literals, Constants, and Naming Rules

- **Literals** are fixed values written directly in code (`42`, `3.14`, `'Z'`, `"Java"`, `true`). Use underscores in numeric literals like `1_000_000` for readability.
- **Constants** use the `final` keyword so their value cannot be reassigned once set. By convention, constants use `UPPER_SNAKE_CASE`:
  ```java
  final double PI = 3.14159;
  final int BOARD_WIDTH = 600;
  ```
- **Java naming rules (`camelCase`):** Variable names start with a lowercase letter (`firstName`, `highScore`, `isGameOver`), cannot start with a digit, cannot contain spaces or hyphens, and cannot be Java reserved keywords (`class`, `int`, `public`, etc.).

---

## Type Casting (Widening & Narrowing)

Converting one numeric type into another is called **casting**:

- **Widening (automatic):** Smaller type → larger type (`byte` → `short` → `int` → `long` → `float` → `double`). No data is lost.
  ```java
  int points = 50;
  double exactPoints = points; // 50.0
  ```
- **Narrowing (manual):** Larger type → smaller type. You must put `(targetType)` in parentheses because precision or decimals may be lost:
  ```java
  double gpa = 3.92;
  int wholeGpa = (int) gpa; // 3 (truncates, does not round)
  ```

---

## Runnable Example

Compile and run [`VariablesDemo.java`](./VariablesDemo.java):

```shell
cd 02_Day_Variables_and_data_types
javac VariablesDemo.java
java VariablesDemo
```

---

🌕 You completed Day 2 and learned how Java manages memory and types. Time to practice!

## 💻 Exercises - Day 2

### Exercises: Level 1

1. Inside `02_Day_Variables_and_data_types/`, create `ProfileCard.java`.
2. Declare variables for `firstName` (`String`), `age` (`int`), `heightInMeters` (`double`), `bloodGroup` (`char`), and `isLearningJava` (`boolean`).
3. Print all variables with descriptive labels using `System.out.println`.
4. Declare a `final int DAYS_IN_CHALLENGE = 30;` constant and print it.

### Exercises: Level 2

1. Declare an `int` variable `numA = 10` and a `double` variable `numB = 3.5`. Store their sum in a `double` variable and print the result.
2. Perform a narrowing cast from `double temperature = 98.6` to an `int` and print both values to observe truncation.
3. Declare a `long` variable holding `7_900_000_000L` and a `float` variable holding `9.81f`. Observe what compiler error occurs if you omit the `L` or `f` suffix.

### Exercises: Level 3

1. Explore `char` arithmetic: declare `char letter = 'A';`, cast it to `(int) letter` to print its ASCII/Unicode value (`65`), then cast `(char) (letter + 1)` to print `'B'`.
2. Swap the values of two `int` variables (`a = 15`, `b = 42`) using a temporary third variable, then try swapping two `int` variables without a third variable using arithmetic (`+` and `-`).

🎉 CONGRATULATIONS ! 🎉

[<< Day 1](../README.md) | [Day 3 >>](../03_Day_User_input_and_scanner/03_user_input_and_scanner.md)
