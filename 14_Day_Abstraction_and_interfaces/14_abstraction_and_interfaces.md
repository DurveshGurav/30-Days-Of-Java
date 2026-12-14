<div align="center">
  <h1>30 Days Of Java: Day 14 - Abstraction & Interfaces</h1>
  <sub>Hiding implementation complexity with <code>abstract</code> classes and composing capabilities via <code>interface</code> contracts.</sub>
</div>

[<< Day 13](../13_Day_Inheritance_and_super/13_inheritance_and_super.md) | [Day 15 >>](../15_Day_Polymorphism_and_composition/15_polymorphism_and_composition.md)

- [📘 Day 14](#-day-14)
  - [What Is Abstraction?](#what-is-abstraction)
  - [Abstract Classes & Methods](#abstract-classes--methods)
  - [Interfaces (`implements`)](#interfaces-implements)
  - [Multiple Inheritance via Interfaces](#multiple-inheritance-via-interfaces)
  - [Abstract Class vs. Interface: When to Use Which?](#abstract-class-vs-interface-when-to-use-which)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 14](#-exercises---day-14)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 14

## What Is Abstraction?

**Abstraction** means exposing *what* an object can do while hiding *how* it does it internally. Think of driving a car: you press the brake pedal (`brake()`) without needing to manage hydraulic pressure directly.

---

## Abstract Classes & Methods

An **`abstract class`** cannot be instantiated with `new`. It acts as a partial template that can contain both regular concrete methods and **`abstract` methods** (method signatures without a body `{ }`) that subclasses **must** override:

```java
abstract class Shape {
    abstract double area(); // Subclasses must implement this
}
```

---

## Interfaces (`implements`)

An **`interface`** is a contract specifying a set of behaviors a class agrees to provide. Unlike `extends`, a class uses `implements`—and can implement **multiple** interfaces separated by commas:

```java
interface KeyListener {
    void keyPressed(KeyEvent e);
    void keyReleased(KeyEvent e);
    void keyTyped(KeyEvent e);
}
```

Every Swing game you build in Days 23–29 implements interfaces like `ActionListener`, `KeyListener`, and `MouseListener`!

---

## Multiple Inheritance via Interfaces

Java forbids `class C extends A, B`, but allows:

```java
class Fish implements Prey, Predator { ... }
```

Since Java 8, interfaces can also contain `default` and `static` methods with bodies.

---

## Abstract Class vs. Interface: When to Use Which?

| Feature | Abstract Class | Interface |
|---|---|---|
| Multiple inheritance | No (single `extends`) | Yes (`implements A, B, C`) |
| Instance fields / state | Yes (`private int hp`) | No (constants `public static final` only) |
| Constructors | Yes | No |
| Best for | Shared base state & identity (*"is-a"*) | Shared capability (*"can-do"*, e.g., `Drawable`, `KeyListener`) |

---

## Runnable Example

Compile and run [`InterfacesDemo.java`](./InterfacesDemo.java):

```shell
cd 14_Day_Abstraction_and_interfaces
javac InterfacesDemo.java
java InterfacesDemo
```

---

🌕 Day 14 complete! Interfaces unlock event listeners in Swing and clean decoupled code.

## 💻 Exercises - Day 14

### Exercises: Level 1

1. Create an abstract class `Appliance` with abstract `turnOn()` and concrete `plugIn()`. Implement `Fan` and `Lamp` subclasses.
2. Create a `Playable` interface with `void play()` and implement it in `Guitar` and `Piano`.

### Exercises: Level 2

1. Create interfaces `Flyable` (`fly()`) and `Swimmable` (`swim()`), then implement both in a `Duck` class and only `Swimmable` in a `Penguin` class.
2. Add a `default` method `warmUp()` to `Playable` and call it from `main`.

### Exercises: Level 3

1. Build a mini **Payment System** with a `PaymentMethod` interface (`boolean pay(double amount)`) implemented by `CreditCard`, `PayPal`, and `GiftCard` (with balance tracking).
2. Design a `Collidable` interface (`Rectangle getBounds()`, `void onCollide(Collidable other)`) and implement it on two simple game objects (`PlayerBox` and `Coin`).

🎉 CONGRATULATIONS ! 🎉

[<< Day 13](../13_Day_Inheritance_and_super/13_inheritance_and_super.md) | [Day 15 >>](../15_Day_Polymorphism_and_composition/15_polymorphism_and_composition.md)
