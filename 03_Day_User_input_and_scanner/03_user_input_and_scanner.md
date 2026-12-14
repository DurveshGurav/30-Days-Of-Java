<div align="center">
  <h1>30 Days Of Java: Day 3 - User Input & Scanner</h1>
  <sub>Making interactive console programs with <code>java.util.Scanner</code> and building a Mad Libs game.</sub>
</div>

[<< Day 2](../02_Day_Variables_and_data_types/02_variables_and_data_types.md) | [Day 4 >>](../04_Day_Operators_and_math/04_operators_and_math.md)

- [📘 Day 3](#-day-3)
  - [Introducing `Scanner`](#introducing-scanner)
  - [Common `Scanner` Methods](#common-scanner-methods)
  - [The Infamous Newline Buffer Pitfall](#the-infamous-newline-buffer-pitfall)
  - [Closing the `Scanner`](#closing-the-scanner)
  - [Project: Mad Libs Game](#project-mad-libs-game)
  - [💻 Exercises - Day 3](#-exercises---day-3)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 3

## Introducing `Scanner`

Programs become much more interesting when users can type input while the program runs. Java provides the `Scanner` class inside the `java.util` package to read keyboard input (`System.in`).

To use it, import `Scanner` at the very top of your file (above `public class ...`), then create a `Scanner` object:

```java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);
```

---

## Common `Scanner` Methods

| Method | What It Reads | Example Input |
|---|---|---|
| `scanner.nextLine()` | An entire line of text (including spaces) | `"Java Programming"` |
| `scanner.next()` | A single word (stops at first space) | `"Java"` |
| `scanner.nextInt()` | A whole `int` number | `42` |
| `scanner.nextDouble()` | A decimal `double` number | `9.99` |
| `scanner.nextBoolean()` | `true` or `false` | `true` |

```java
System.out.print("Enter your name: ");
String name = scanner.nextLine();

System.out.print("Enter your age: ");
int age = scanner.nextInt();

System.out.println("Hello " + name + ", you are " + age + " years old.");
```

---

## The Infamous Newline Buffer Pitfall

One of the most common beginner bugs in Java happens when you call `nextInt()` or `nextDouble()` and **then** call `nextLine()`:

```java
System.out.print("Enter your age: ");
int age = scanner.nextInt(); // Reads 25, leaves '\n' (Enter key) in the buffer!

System.out.print("Enter your favorite color: ");
String color = scanner.nextLine(); // Immediately consumes the leftover '\n' and skips input!
```

**The Fix:** Always add an extra `scanner.nextLine();` right after `nextInt()`, `nextDouble()`, or `next()` to flush the leftover newline before reading a line of text:

```java
int age = scanner.nextInt();
scanner.nextLine(); // Consume leftover newline

String color = scanner.nextLine(); // Now waits properly for user input
```

---

## Closing the `Scanner`

At the end of `main`, call `scanner.close();` to release the input stream resource cleanly. (Avoid closing `System.in` inside a helper method if `main` still needs to read more input later.)

---

## Project: Mad Libs Game

Compile and run [`MadLibsGame.java`](./MadLibsGame.java) to play an interactive story generator:

```shell
cd 03_Day_User_input_and_scanner
javac MadLibsGame.java
java MadLibsGame
```

Notice how `MadLibsGame.java` combines `nextLine()`, `nextInt()`, and the buffer-clearing `scanner.nextLine()` call.

---

🌕 Great work on Day 3! Your Java programs can now hold conversations with the user.

## 💻 Exercises - Day 3

### Exercises: Level 1

1. Create `GreetingInput.java` and ask the user for their first name and favorite programming language, then print `"Welcome, <name>! Enjoy learning <language>."`.
2. Ask the user for two integers using `nextInt()` and print their sum.

### Exercises: Level 2

1. Build a **Rectangle Area Calculator** (`RectangleArea.java`): prompt the user for `width` and `height` as `double` values, compute `area = width * height`, and print the result.
2. Build a **Student Percentage Calculator** (inspired by classic beginner practice): ask for marks out of `100` in 5 subjects (`int` or `double`), compute the total and overall percentage, and print them cleanly.

### Exercises: Level 3

1. Create `SurveyForm.java` that alternates between numeric inputs (`age`, `gpa`) and multi-word string inputs (`fullName`, `dreamCity`, `hobby`) without skipping any prompt.
2. Enhance `MadLibsGame.java` by adding two more prompts (a `double` price and a `boolean` true/false question) and weaving them naturally into the final story.

🎉 CONGRATULATIONS ! 🎉

[<< Day 2](../02_Day_Variables_and_data_types/02_variables_and_data_types.md) | [Day 4 >>](../04_Day_Operators_and_math/04_operators_and_math.md)
