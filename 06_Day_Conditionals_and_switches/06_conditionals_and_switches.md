<div align="center">
  <h1>30 Days Of Java: Day 6 - Conditionals & Enhanced Switches</h1>
  <sub>Making decisions with <code>if/else</code>, logical operators, ternary expressions, and modern Java <code>switch</code> blocks.</sub>
</div>

[<< Day 5](../05_Day_Strings_and_printf/05_strings_and_printf.md) | [Day 7 >>](../07_Day_Loops/07_loops.md)

- [📘 Day 6](#-day-6)
  - [`if`, `else if`, and `else`](#if-else-if-and-else)
  - [Relational & Logical Operators (`&&`, `||`, `!`)](#relational--logical-operators--)
  - [The Ternary Operator (`? :`)](#the-ternary-operator--)
  - [Enhanced `switch` Statements & Expressions](#enhanced-switch-statements--expressions)
  - [Project: Console Calculator](#project-console-calculator)
  - [💻 Exercises - Day 6](#-exercises---day-6)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 6

## `if`, `else if`, and `else`

Decision-making lets your program branch based on conditions that evaluate to `true` or `false`:

```java
int score = 82;

if (score >= 90) {
    System.out.println("Grade: A");
} else if (score >= 80) {
    System.out.println("Grade: B");
} else if (score >= 70) {
    System.out.println("Grade: C");
} else {
    System.out.println("Keep practicing!");
}
```

Nested `if` statements let you check a secondary condition only when the outer condition holds (for example, checking `isStudent` and `isSenior` discounts separately).

---

## Relational & Logical Operators (`&&`, `||`, `!`)

- **Relational:** `==`, `!=`, `>`, `<`, `>=`, `<=`
- **Logical:**
  - `&&` (**AND**): `true` only if **both** sides are `true`.
  - `||` (**OR**): `true` if **at least one** side is `true`.
  - `!` (**NOT**): flips `true` to `false` and `false` to `true`.

```java
int temp = 22;
boolean isSunny = true;

if (temp >= 18 && temp <= 30 && isSunny) {
    System.out.println("Great weather for a walk!");
}
```

---

## The Ternary Operator (`? :`)

A concise shorthand for a simple `if / else` assignment:

```java
// variable = (condition) ? valueIfTrue : valueIfFalse;
int hp = 0;
String status = (hp > 0) ? "Alive" : "Game Over";
System.out.println(status); // "Game Over"
```

---

## Enhanced `switch` Statements & Expressions

Classic `switch` blocks required `break;` after every `case` to avoid falling through. Modern Java (14+) provides **enhanced switch** with `->`:

```java
String day = "Saturday";

String schedule = switch (day) {
    case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> "Workday";
    case "Saturday", "Sunday" -> "Weekend!";
    default -> "Invalid day";
};

System.out.println(schedule);
```

Notice how multiple values can share one `case`, no `break` is needed, and `switch` can even return a value directly!

---

## Project: Console Calculator

Compile and run [`ConsoleCalculator.java`](./ConsoleCalculator.java) to test enhanced `switch`, zero-division guards, and the ternary operator:

```shell
cd 06_Day_Conditionals_and_switches
javac ConsoleCalculator.java
java ConsoleCalculator
```

---

🌕 Day 6 complete! Your programs can now make smart decisions and guard against invalid input.

## 💻 Exercises - Day 6

### Exercises: Level 1

1. Ask the user for an integer and print whether it is **even** or **odd** using the ternary operator (`% 2 == 0`).
2. Check if a user-supplied age qualifies for an adult ticket (`>= 18`), child ticket (`< 12`), or teen ticket (`12–17`).

### Exercises: Level 2

1. **Temperature Converter:** Ask the user for a temperature and unit (`C` or `F`), then convert Celsius $\leftrightarrow$ Fahrenheit using an enhanced `switch` and `printf`.
2. **Weight Converter:** Convert kilograms to pounds (`* 2.20462`) or pounds to kilograms (`/ 2.20462`) based on menu choice `1` or `2`.
3. **Leap Year Checker:** A year is a leap year if `(year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)`. Write a program that checks any year.

### Exercises: Level 3

1. **Progressive Income Tax Calculator:** Prompt for annual income and apply tiered brackets (0% up to \$25,000; 10% from \$25,000–\$50,000; 20% from \$50,000–\$100,000; 30% above \$100,000) cleanly with nested or chained `if/else` logic.
2. Build a **Username Validator**: a valid username must be 4–12 characters long, contain no spaces (`!name.contains(" ")`), and contain no underscores. Print a specific error message for each failed rule.

🎉 CONGRATULATIONS ! 🎉

[<< Day 5](../05_Day_Strings_and_printf/05_strings_and_printf.md) | [Day 7 >>](../07_Day_Loops/07_loops.md)
