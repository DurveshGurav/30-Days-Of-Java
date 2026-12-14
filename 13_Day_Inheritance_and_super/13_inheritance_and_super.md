<div align="center">
  <h1>30 Days Of Java: Day 13 - Inheritance & <code>super</code></h1>
  <sub>Reusing shared behavior with <code>extends</code>, chaining constructors with <code>super</code>, and customizing subclasses via <code>@Override</code>.</sub>
</div>

[<< Day 12](../12_Day_Static_and_encapsulation/12_static_and_encapsulation.md) | [Day 14 >>](../14_Day_Abstraction_and_interfaces/14_abstraction_and_interfaces.md)

- [📘 Day 13](#-day-13)
  - [What Is Inheritance (`extends`)?](#what-is-inheritance-extends)
  - [The `super` Keyword & Constructor Chaining](#the-super-keyword--constructor-chaining)
  - [Method Overriding (`@Override`)](#method-overriding-override)
  - [The `Object` Root Class & `final` Keyword](#the-object-root-class--final-keyword)
  - [Why This Matters for Swing Games](#why-this-matters-for-swing-games)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 13](#-exercises---day-13)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 13

## What Is Inheritance (`extends`)?

**Inheritance** allows a **child class (subclass)** to inherit fields and methods from a **parent class (superclass)** using the `extends` keyword—modeling an **"is-a"** relationship (e.g., a `Dog` *is an* `Animal`; a `GamePanel` *is a* `JPanel`).

Java supports **single class inheritance**: a class can `extends` only one direct parent class, though multi-level chains (`Organism` → `Animal` → `Dog`) are valid.

---

## The `super` Keyword & Constructor Chaining

`super` refers to the immediate parent class:

1. **`super(args)`** calls the parent class constructor and **must be the first statement** inside the child constructor.
2. **`super.methodName()`** invokes the parent's version of an overridden method.

```java
class Dog extends Animal {
    String breed;

    Dog(String name, int age, String breed) {
        super(name, age); // Must be line 1
        this.breed = breed;
    }
}
```

---

## Method Overriding (`@Override`)

When a subclass provides its own implementation of a method already defined in its parent, that is **method overriding**. Always add the `@Override` annotation so the compiler verifies you matched the parent method signature accurately.

---

## The `Object` Root Class & `final` Keyword

- Every class in Java implicitly inherits from `java.lang.Object` (which provides `toString()`, `equals()`, and `hashCode()`).
- Marking a method `final` prevents subclasses from overriding it; marking a class `final` prevents anyone from extending it (like `String`).

---

## Why This Matters for Swing Games

Starting on Day 21, every game board we build will write:

```java
public class SnakeGame extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Clears background via JPanel
        // Custom drawing goes here!
    }
}
```

Understanding `extends`, `@Override`, and `super` makes Swing effortless.

---

## Runnable Example

Compile and run [`InheritanceDemo.java`](./InheritanceDemo.java):

```shell
cd 13_Day_Inheritance_and_super
javac InheritanceDemo.java
java InheritanceDemo
```

---

🌕 Day 13 complete! You now understand inheritance and why Swing components use `extends JPanel`.

## 💻 Exercises - Day 13

### Exercises: Level 1

1. Create a `Vehicle` base class (`speed`, `go()`, `stop()`) and two subclasses `Bike` and `Truck`.
2. Override `go()` in `Bike` to print `"Pedaling down the street!"`.

### Exercises: Level 2

1. Create a `Person` superclass (`name`, `age`) with a constructor, then create `Employee extends Person` adding `salary` initialized via `super(name, age)`.
2. Override `toString()` in `Employee` so it reuses `super.toString()` or prints all three fields.

### Exercises: Level 3

1. Build a 3-level game entity hierarchy: `Entity(x, y)` → `MovingEntity(vx, vy)` with `move()` → `Player(score)` and `Enemy(damage)`.
2. Test overriding `update()` across all levels while calling `super.update()`.

🎉 CONGRATULATIONS ! 🎉

[<< Day 12](../12_Day_Static_and_encapsulation/12_static_and_encapsulation.md) | [Day 14 >>](../14_Day_Abstraction_and_interfaces/14_abstraction_and_interfaces.md)
