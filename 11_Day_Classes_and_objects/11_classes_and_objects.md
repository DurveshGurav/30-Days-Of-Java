<div align="center">
  <h1>30 Days Of Java: Day 11 - Classes, Objects & Constructors</h1>
  <sub>Designing blueprints with classes, instantiating objects, overloading constructors, and managing arrays of objects.</sub>
</div>

[<< Day 10](../10_Day_2D_arrays/10_2d_arrays.md) | [Day 12 >>](../12_Day_Static_and_encapsulation/12_static_and_encapsulation.md)

- [📘 Day 11](#-day-11)
  - [Object-Oriented Programming (OOP)](#object-oriented-programming-oop)
  - [Classes and Objects](#classes-and-objects)
  - [Constructors and the `this` Keyword](#constructors-and-the-this-keyword)
  - [Overloaded Constructors](#overloaded-constructors)
  - [Arrays of Objects](#arrays-of-objects)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 11](#-exercises---day-11)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 11

## Object-Oriented Programming (OOP)

Procedural programming organizes code around isolated functions and loose variables. **Object-Oriented Programming (OOP)** bundles **attributes** (data/state) and **methods** (behavior) together into reusable **objects**—just like real-world entities or game characters (`Player`, `Ghost`, `Tile`).

---

## Classes and Objects

- A **class** is the **blueprint** (e.g., `Car`).
- An **object** is an **instance** built from that blueprint with `new` (e.g., `car1`, `car2`).

```java
Car myCar = new Car("Toyota", "Supra", 2024, "Red");
myCar.drive();
```

---

## Constructors and the `this` Keyword

A **constructor** is a special method that runs automatically when `new` creates an object. Its name **must match the class name** and it has **no return type** (not even `void`):

```java
class Player {
    String name;
    int health;

    Player(String name, int health) {
        this.name = name;     // 'this.name' refers to the object's field
        this.health = health; // 'health' refers to the constructor parameter
    }
}
```

---

## Overloaded Constructors

Just like regular methods, a class can define **multiple constructors** with different parameter lists, and one constructor can call another via `this(...)`:

```java
class Player {
    String name;
    int health;

    Player() {
        this("Hero", 100); // Delegates to the 2-arg constructor
    }

    Player(String name, int health) {
        this.name = name;
        this.health = health;
    }
}
```

---

## Arrays of Objects

You can store multiple objects in an array—which is exactly how games store tiles, enemies, or cards:

```java
Car[] garage = {
    new Car("Toyota", "Supra", 2024, "Red"),
    new Car("Honda", "Civic")
};

for (Car c : garage) {
    c.drive();
}
```

---

## Runnable Example

Compile and run [`CarDemo.java`](./CarDemo.java):

```shell
cd 11_Day_Classes_and_objects
javac CarDemo.java
java CarDemo
```

---

🌕 Day 11 complete! Welcome to Object-Oriented Java.

## 💻 Exercises - Day 11

### Exercises: Level 1

1. Create a `Student` class with fields `name`, `id`, and `gpa`, plus a `study()` method, and instantiate two students in `main`.
2. Add a parameterized constructor using `this` to initialize all fields of `Student`.

### Exercises: Level 2

1. Create a `Book` class with **3 overloaded constructors**: `(title)`, `(title, author)`, and `(title, author, pages)`.
2. Store 4 `Book` objects in a `Book[] library` array and loop through it to print every book's details.

### Exercises: Level 3

1. Build a `Rectangle` class with `width`, `height`, `getArea()`, `getPerimeter()`, and `isSquare()`. Test an array of 3 rectangles in `main`.
2. Design a `GameEnemy` class with `name`, `x`, `y`, `hp`, and methods `move(int dx, int dy)` and `takeDamage(int dmg)` (ensuring `hp` never drops below `0`).

🎉 CONGRATULATIONS ! 🎉

[<< Day 10](../10_Day_2D_arrays/10_2d_arrays.md) | [Day 12 >>](../12_Day_Static_and_encapsulation/12_static_and_encapsulation.md)
