<div align="center">
  <h1>30 Days Of Java: Day 12 - Static, Packages & Encapsulation</h1>
  <sub>Sharing class-level state with <code>static</code>, protecting fields with access modifiers and getters/setters, and organizing packages.</sub>
</div>

[<< Day 11](../11_Day_Classes_and_objects/11_classes_and_objects.md) | [Day 13 >>](../13_Day_Inheritance_and_super/13_inheritance_and_super.md)

- [📘 Day 12](#-day-12)
  - [The `static` Keyword](#the-static-keyword)
  - [Packages and `import`](#packages-and-import)
  - [Access Modifiers](#access-modifiers)
  - [Encapsulation (Getters & Setters)](#encapsulation-getters--setters)
  - [The `toString()` Method](#the-tostring-method)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 12](#-exercises---day-12)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 12

## The `static` Keyword

- **Instance members** belong to each individual object (each `BankAccount` has its own `balance`).
- **`static` members** belong to the **class itself** and are shared across every instance (e.g., `totalAccounts` or `Math.pow()`).

```java
System.out.println(BankAccount.getTotalAccounts()); // Accessed via ClassName, not an object
```

---

## Packages and `import`

A **package** is a folder namespace that groups related classes and prevents naming conflicts (like `java.util.Scanner` or `javax.swing.JFrame`):

```java
package com.example.game; // Must be the very first line if used

import java.util.ArrayList;
```

In larger projects, directory structure mirrors the package name (`com/example/game/Player.java`).

---

## Access Modifiers

| Modifier | Same Class | Same Package | Subclass (other pkg) | Anywhere |
|---|---|---|---|---|
| `public` | Yes | Yes | Yes | Yes |
| `protected` | Yes | Yes | Yes | No |
| *(default / package-private)* | Yes | Yes | No | No |
| `private` | Yes | No | No | No |

---

## Encapsulation (Getters & Setters)

**Encapsulation** is the first pillar of OOP: hide internal data using `private` fields and expose controlled `public` methods (getters/setters) that validate changes:

```java
public class Player {
    private int health = 100;

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(100, health)); // Clamped 0..100
    }
}
```

---

## The `toString()` Method

Every Java class inherits `toString()` from `Object`. By default it prints a memory hash (`Car@6d06d69c`), so override it with `@Override public String toString()` to print readable summaries automatically whenever you pass an object to `System.out.println(obj)`.

---

## Runnable Example

Compile and run [`BankAccountDemo.java`](./BankAccountDemo.java):

```shell
cd 12_Day_Static_and_encapsulation
javac BankAccountDemo.java
java BankAccountDemo
```

---

🌕 Day 12 complete! Encapsulation keeps game state and business logic clean and bug-resistant.

## 💻 Exercises - Day 12

### Exercises: Level 1

1. Create a `Friend` class with a `static int numberOfFriends` counter incremented in the constructor, create 3 friends, and print `Friend.numberOfFriends`.
2. Add `@Override public String toString()` to a `Movie` class (`title`, `year`, `rating`).

### Exercises: Level 2

1. Create an encapsulated `Product` class with `private` fields `name`, `price`, and `stock`. Reject negative `price` or `stock` inside the setters.
2. Create a `User` class with a `private String password` and a `setPassword(String pwd)` method that only accepts passwords with 8 or more characters.

### Exercises: Level 3

1. Build a `Scoreboard` utility class with a `static int highScore` and methods `recordScore(int score)` and `resetHighScore()`.
2. Create two files inside a package folder `mypackage/` (e.g., `Helper.java` in `package mypackage;`) and import it from a main class outside `mypackage/`, compiling with `javac -d .` to verify package compilation.

🎉 CONGRATULATIONS ! 🎉

[<< Day 11](../11_Day_Classes_and_objects/11_classes_and_objects.md) | [Day 13 >>](../13_Day_Inheritance_and_super/13_inheritance_and_super.md)
