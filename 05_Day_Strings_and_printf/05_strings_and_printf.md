<div align="center">
  <h1>30 Days Of Java: Day 5 - Strings & <code>printf</code> Formatting</h1>
  <sub>Manipulating immutable text with <code>String</code> methods, formatting output with <code>printf</code>, and building a Compound Interest Calculator.</sub>
</div>

[<< Day 4](../04_Day_Operators_and_math/04_operators_and_math.md) | [Day 6 >>](../06_Day_Conditionals_and_switches/06_conditionals_and_switches.md)

- [📘 Day 5](#-day-5)
  - [Java Strings Are Immutable](#java-strings-are-immutable)
  - [Essential `String` Methods](#essential-string-methods)
  - [Comparing Strings (`equals` vs `==`)](#comparing-strings-equals-vs-)
  - [Extracting Substrings (`substring`)](#extracting-substrings-substring)
  - [Formatted Output with `System.out.printf`](#formatted-output-with-systemoutprintf)
  - [Project: Compound Interest Calculator](#project-compound-interest-calculator)
  - [💻 Exercises - Day 5](#-exercises---day-5)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 5

## Java Strings Are Immutable

In Java, a `String` object cannot be changed after creation. Methods like `toUpperCase()` or `replace()` do **not** modify the original string—they return a **new** `String`:

```java
String name = "  java learner  ";
String cleaned = name.trim().toUpperCase();
System.out.println(name);    // Still "  java learner  "
System.out.println(cleaned); // "JAVA LEARNER"
```

---

## Essential `String` Methods

| Method | What It Returns | Example (`s = "Hello Java"`) |
|---|---|---|
| `length()` | Number of characters | `s.length()` → `10` |
| `charAt(i)` | Character at index `i` (0-based) | `s.charAt(0)` → `'H'` |
| `indexOf(str)` | First index of substring (`-1` if missing) | `s.indexOf("Java")` → `6` |
| `toUpperCase()` / `toLowerCase()` | Case-converted copy | `"HELLO JAVA"` |
| `trim()` | Removes leading & trailing spaces | `"  hi  ".trim()` → `"hi"` |
| `replace(old, new)` | Replaces matching text | `s.replace("Java", "World")` |
| `contains(str)` | `true` if substring exists | `s.contains("Java")` → `true` |
| `isEmpty()` | `true` if length is `0` | `"".isEmpty()` → `true` |

---

## Comparing Strings (`equals` vs `==`)

Never compare string contents with `==`! The `==` operator checks whether two variables point to the **exact same memory object**, not whether their text matches. Always use `.equals()` or `.equalsIgnoreCase()`:

```java
String a = new String("Java");
String b = "Java";

System.out.println(a == b);               // false (different objects)
System.out.println(a.equals(b));          // true (same characters)
System.out.println(a.equalsIgnoreCase("java")); // true
```

---

## Extracting Substrings (`substring`)

`substring(startIndex)` slices from `startIndex` to the end, and `substring(startIndex, endIndex)` slices from `startIndex` (inclusive) up to `endIndex` (exclusive):

```java
String email = "player1@javagames.com";
int atIndex = email.indexOf('@');

String username = email.substring(0, atIndex);      // "player1"
String domain = email.substring(atIndex + 1);       // "javagames.com"
```

---

## Formatted Output with `System.out.printf`

`System.out.printf` formats text cleanly using placeholders (`%[flags][width][.precision]specifier`):

| Specifier | Type | Example | Output |
|---|---|---|---|
| `%s` | `String` | `printf("Hi %s", "Sam")` | `Hi Sam` |
| `%d` | integer (`int`, `long`) | `printf("Level %02d", 5)` | `Level 05` |
| `%f` | decimal (`double`, `float`) | `printf("$%,.2f", 1250.5)` | `$1,250.50` |
| `%c` | `char` | `printf("Grade: %c", 'A')` | `Grade: A` |
| `%b` | `boolean` | `printf("Active: %b", true)` | `Active: true` |
| `%n` | platform newline | portable line break | newline |

---

## Project: Compound Interest Calculator

Compile and run [`CompoundInterestCalculator.java`](./CompoundInterestCalculator.java) to compute investment growth $A = P\left(1 + \frac{r}{n}\right)^{nt}$ with formatted currency output:

```shell
cd 05_Day_Strings_and_printf
javac CompoundInterestCalculator.java
java CompoundInterestCalculator
```

---

🌕 Halfway to Day 10! You now handle text and financial formatting cleanly.

## 💻 Exercises - Day 5

### Exercises: Level 1

1. Declare `String title = "  30 Days Of Java  ";`, trim it, convert it to lowercase, and print its character count.
2. Use `replace(' ', '_')` to turn `"Hello World Java"` into `"Hello_World_Java"`.
3. Use `System.out.printf` to print a product name, quantity (`%d`), and price (`$%.2f`) on one aligned line.

### Exercises: Level 2

1. **Email Slicer:** Ask the user for an email address via `Scanner`, verify it contains `'@'` using `contains("@")`, and extract the username and domain with `indexOf` and `substring`.
2. Format a 3-row receipt table using `printf` width specifiers (`%-15s %5d $%8.2f%n`) so columns align neatly.

### Exercises: Level 3

1. Build a **Username Normalizer** that accepts a full name (e.g., `"  Ada   Lovelace  "`), replaces spaces with underscores, lowercases it, and checks whether it contains `"admin"` using `equalsIgnoreCase` or `contains`.
2. Extend `CompoundInterestCalculator.java` to also calculate and print the **difference** between annual compounding (`n = 1`) and monthly compounding (`n = 12`).

🎉 CONGRATULATIONS ! 🎉

[<< Day 4](../04_Day_Operators_and_math/04_operators_and_math.md) | [Day 6 >>](../06_Day_Conditionals_and_switches/06_conditionals_and_switches.md)
