<div align="center">
  <h1>30 Days Of Java: Day 15 - Polymorphism & Composition</h1>
  <sub>Writing flexible code with runtime polymorphism, dynamic method dispatch, aggregation, and composition.</sub>
</div>

[<< Day 14](../14_Day_Abstraction_and_interfaces/14_abstraction_and_interfaces.md) | [Day 16 >>](../16_Day_Wrapper_classes_and_collections/16_wrapper_classes_and_collections.md)

- [📘 Day 15](#-day-15)
  - [What Is Polymorphism?](#what-is-polymorphism)
  - [Dynamic Method Dispatch (Runtime Polymorphism)](#dynamic-method-dispatch-runtime-polymorphism)
  - [`instanceof` & Safe Casting](#instanceof--safe-casting)
  - [Aggregation vs. Composition ("Has-A" Relationships)](#aggregation-vs-composition-has-a-relationships)
  - [Anonymous Classes & Lambda Preview](#anonymous-classes--lambda-preview)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 15](#-exercises---day-15)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 15

## What Is Polymorphism?

**Polymorphism** (*"many forms"*) allows an object to be treated as its parent type or interface while still executing its own specialized behavior.

- **Compile-time polymorphism:** Method overloading (same name, different parameters).
- **Runtime polymorphism:** Method overriding accessed through a parent or interface reference.

---

## Dynamic Method Dispatch (Runtime Polymorphism)

When you store `SportsCar`, `Motorcycle`, and `Boat` inside a single `Vehicle[]` array, calling `v.go()` picks the **actual runtime object's** method automatically:

```java
Vehicle myRide = new Motorcycle(new Engine("600cc"));
myRide.go(); // Calls Motorcycle.go(), NOT Vehicle.go()
```

---

## `instanceof` & Safe Casting

Before calling a subclass-specific method on a parent reference, verify its runtime type with pattern-matching `instanceof` (Java 16+):

```java
if (v instanceof SportsCar car) {
    // Safely use 'car' here
}
```

---

## Aggregation vs. Composition ("Has-A" Relationships)

Inheritance models **"is-a"**; object ownership models **"has-a"**:

- **Aggregation (weak "has-a"):** One object holds references to objects that can exist independently (a `Library` has `Book`s; if the library closes, the books still exist).
- **Composition (strong "part-of"):** An object creates and owns its parts (a `Car` has an `Engine`; a `GameWindow` owns its `GameBoard`).

---

## Anonymous Classes & Lambda Preview

Instead of creating a named class file for a one-off interface implementation (like a button click handler), Java lets you write an **anonymous class**—or even shorter, a **lambda expression** (`->`) when the interface has a single abstract method:

```java
Runnable task = () -> System.out.println("Lambda running!");
task.run();
```

We will use lambdas constantly with Swing buttons and `Timer` loops starting on Day 21!

---

## Runnable Example

Compile and run [`PolymorphismDemo.java`](./PolymorphismDemo.java):

```shell
cd 15_Day_Polymorphism_and_composition
javac PolymorphismDemo.java
java PolymorphismDemo
```

---

🌕 Halfway through the 30-day challenge! You now command all four pillars of OOP.

## 💻 Exercises - Day 15

### Exercises: Level 1

1. Create an `Animal` base class with `speak()`, override it in `Dog` and `Cow`, and store both in an `Animal[]` array to demonstrate dynamic dispatch.
2. Create an `Engine` class and compose it inside a `Car` class.

### Exercises: Level 2

1. Ask the user to choose `1` (`Dog`) or `2` (`Cat`) at runtime, assign the matching instance to an `Animal pet` variable, and call `pet.speak()`.
2. Model a `Playlist` (aggregation) containing an array of `Song` objects (`title`, `artist`, `durationSeconds`) with a `getTotalDuration()` method.

### Exercises: Level 3

1. Create a `Notification` interface (`send(String msg)`) with `EmailNotification`, `SmsNotification`, and `PushNotification` implementations, plus an anonymous-class `ConsoleNotification` in `main`. Process all four in a single loop.
2. Refactor a polymorphic `GameEntity[]` loop (`Player`, `Coin`, `Spike`) where each entity implements `update()` and `render()` differently.

🎉 CONGRATULATIONS ! 🎉

[<< Day 14](../14_Day_Abstraction_and_interfaces/14_abstraction_and_interfaces.md) | [Day 16 >>](../16_Day_Wrapper_classes_and_collections/16_wrapper_classes_and_collections.md)
