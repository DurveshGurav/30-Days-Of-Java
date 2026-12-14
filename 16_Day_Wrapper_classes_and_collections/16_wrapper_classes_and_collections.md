<div align="center">
  <h1>30 Days Of Java: Day 16 - Wrapper Classes & Collections</h1>
  <sub>Working with <code>Integer</code>/<code>Double</code> wrappers, generics, dynamic <code>ArrayList</code>, <code>HashSet</code>, <code>HashMap</code>, and Rock Paper Scissors.</sub>
</div>

[<< Day 15](../15_Day_Polymorphism_and_composition/15_polymorphism_and_composition.md) | [Day 17 >>](../17_Day_Enums_and_slot_machine/17_enums_and_slot_machine.md)

- [📘 Day 16](#-day-16)
  - [Wrapper Classes & Autoboxing](#wrapper-classes--autoboxing)
  - [Generics Preview (`<T>`)](#generics-preview-t)
  - [`ArrayList` (Resizable Arrays)](#arraylist-resizable-arrays)
  - [`HashSet` (Unique Values)](#hashset-unique-values)
  - [`HashMap` (Key-Value Pairs)](#hashmap-key-value-pairs)
  - [Project: Rock Paper Scissors](#project-rock-paper-scissors)
  - [💻 Exercises - Day 16](#-exercises---day-16)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 16

## Wrapper Classes & Autoboxing

Java Collections (like `ArrayList` and `HashMap`) can only store **objects**, not raw primitives (`int`, `double`, `boolean`). Every primitive has a matching **wrapper class**:

| Primitive | Wrapper Class | Parsing String Example |
|---|---|---|
| `int` | `Integer` | `Integer.parseInt("42")` |
| `double` | `Double` | `Double.parseDouble("3.14")` |
| `boolean` | `Boolean` | `Boolean.parseBoolean("true")` |
| `char` | `Character` | `Character.isDigit('5')` |

Java automatically converts between primitives and wrappers via **autoboxing** (`Integer x = 10;`) and **unboxing** (`int y = x;`).

---

## Generics Preview (`<T>`)

Angle brackets `<Type>` tell Java what kind of objects a collection holds so the compiler ensures type safety:

```java
ArrayList<String> items = new ArrayList<>();
```

---

## `ArrayList` (Resizable Arrays)

Unlike fixed-size `[]` arrays, `ArrayList` grows and shrinks dynamically (critical for Snake segments, bullets, and enemy lists in games):

```java
import java.util.ArrayList;
import java.util.Collections;

ArrayList<String> foods = new ArrayList<>();
foods.add("Pizza");
foods.add("Taco");
foods.add(1, "Burger");      // Insert at index 1
foods.set(0, "Sushi");       // Replace index 0
foods.remove("Taco");        // Remove by value
Collections.sort(foods);     // Sort alphabetically
System.out.println(foods.get(0));
System.out.println(foods.size());
```

---

## `HashSet` (Unique Values)

A `HashSet` ignores duplicates and offers $O(1)$ fast `.contains(...)` checks:

```java
HashSet<Character> guessedLetters = new HashSet<>();
guessedLetters.add('a');
guessedLetters.add('a'); // Ignored duplicate
```

---

## `HashMap` (Key-Value Pairs)

A `HashMap<K, V>` maps unique keys to values (great for scores, inventories, or key bindings):

```java
HashMap<String, Double> prices = new HashMap<>();
prices.put("Apple", 0.99);
prices.put("Coffee", 3.50);

System.out.println(prices.get("Coffee")); // 3.5
for (String key : prices.keySet()) {
    System.out.println(key + " -> $" + prices.get(key));
}
```

---

## Project: Rock Paper Scissors

Compile and run [`RockPaperScissors.java`](./RockPaperScissors.java):

```shell
cd 16_Day_Wrapper_classes_and_collections
javac RockPaperScissors.java
java RockPaperScissors
```

---

🌕 Day 16 complete! `ArrayList` and `HashMap` are workhorses in both backend Java and 2D games.

## 💻 Exercises - Day 16

### Exercises: Level 1

1. Create an `ArrayList<String>` of 5 favorite foods, sort them with `Collections.sort()`, and print each item.
2. Parse `"125"` to an `int` using `Integer.parseInt` and `"19.95"` to a `double` using `Double.parseDouble`.

### Exercises: Level 2

1. **Phonebook (`HashMap`):** Store 4 contact names and phone numbers in a `HashMap<String, String>`, let the user look up a name, and print `"Not found"` if missing (`getOrDefault`).
2. **Word Frequency Counter:** Given an array of words, count how many times each word appears using a `HashMap<String, Integer>`.

### Exercises: Level 3

1. Create a `StudentGrades` app using `HashMap<String, ArrayList<Integer>>` so each student maps to a list of exam scores, then print each student's average.
2. Upgrade `RockPaperScissors.java` to support **Best of 5** tournament mode and track win percentage.

🎉 CONGRATULATIONS ! 🎉

[<< Day 15](../15_Day_Polymorphism_and_composition/15_polymorphism_and_composition.md) | [Day 17 >>](../17_Day_Enums_and_slot_machine/17_enums_and_slot_machine.md)
