<div align="center">
  <h1>30 Days Of Java: Day 4 - Operators & Math Class</h1>
  <sub>Arithmetic, operator precedence, <code>Math</code> utilities, <code>Random</code> numbers, and a Shopping Cart program.</sub>
</div>

[<< Day 3](../03_Day_User_input_and_scanner/03_user_input_and_scanner.md) | [Day 5 >>](../05_Day_Strings_and_printf/05_strings_and_printf.md)

- [📘 Day 4](#-day-4)
  - [Arithmetic & Augmented Assignment Operators](#arithmetic--augmented-assignment-operators)
    - [Integer Division Trap](#integer-division-trap)
    - [Increment & Decrement (`++`, `--`)](#increment--decrement--)
    - [Operator Precedence (PEMDAS)](#operator-precedence-pemdas)
  - [The `Math` Class](#the-math-class)
  - [Generating Random Numbers (`Random`)](#generating-random-numbers-random)
  - [Project: Shopping Cart Calculator](#project-shopping-cart-calculator)
  - [💻 Exercises - Day 4](#-exercises---day-4)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 4

## Arithmetic & Augmented Assignment Operators

Java supports standard math operators:

| Operator | Meaning | Example (`x = 10, y = 3`) | Result |
|---|---|---|---|
| `+` | Addition | `x + y` | `13` |
| `-` | Subtraction | `x - y` | `7` |
| `*` | Multiplication | `x * y` | `30` |
| `/` | Division | `x / y` | `3` (integer division!) |
| `%` | Modulus (remainder) | `x % y` | `1` |

Augmented assignment operators shorten updates to a variable:

```java
int coins = 10;
coins += 5;  // coins = coins + 5 -> 15
coins -= 3;  // 12
coins *= 2;  // 24
coins /= 4;  // 6
coins %= 4;  // 2
```

### Integer Division Trap

When **both** operands are `int`, Java discards the decimal portion instead of producing a `double`:

```java
System.out.println(5 / 2);    // Prints 2 (NOT 2.5!)
System.out.println(5 / 2.0);  // Prints 2.5 (at least one operand is double)
```

### Increment & Decrement (`++`, `--`)

- `x++` (post-increment): uses `x` first, then adds `1`.
- `++x` (pre-increment): adds `1` first, then uses the new value.
- `x--` / `--x`: subtracts `1` in the same way.

### Operator Precedence (PEMDAS)

Java evaluates expressions in order: **Parentheses `()` → Multiplication/Division/Modulus `* / %` (left to right) → Addition/Subtraction `+ -` (left to right)**. Always add parentheses when mixing operators to keep formulas readable.

---

## The `Math` Class

The built-in `java.lang.Math` class needs no `import` and gives you constants and static math methods:

```java
System.out.println(Math.PI);           // 3.141592653589793
System.out.println(Math.E);            // 2.718281828459045
System.out.println(Math.pow(2, 5));    // 32.0
System.out.println(Math.sqrt(81));     // 9.0
System.out.println(Math.abs(-14));     // 14
System.out.println(Math.round(3.6));   // 4
System.out.println(Math.ceil(3.1));    // 4.0
System.out.println(Math.floor(3.9));   // 3.0
System.out.println(Math.max(10, 25));  // 25
System.out.println(Math.min(10, 25));  // 10
```

---

## Generating Random Numbers (`Random`)

Games rely heavily on randomness (dice rolls, enemy spawns, loot). Use `java.util.Random`:

```java
import java.util.Random;

Random random = new Random();
int diceRoll = random.nextInt(1, 7); // 1 (inclusive) to 7 (exclusive) -> 1..6 (Java 17+)
double chance = random.nextDouble(); // 0.0 to 1.0
boolean heads = random.nextBoolean();
```

*(In older Java versions before 17, write `random.nextInt(6) + 1` to get `1..6`.)*

---

## Project: Shopping Cart Calculator

Compile and run [`ShoppingCartCalculator.java`](./ShoppingCartCalculator.java):

```shell
cd 04_Day_Operators_and_math
javac ShoppingCartCalculator.java
java ShoppingCartCalculator
```

---

🌕 Day 4 done! You now have the math and randomness toolkit used in every calculator and game.

## 💻 Exercises - Day 4

### Exercises: Level 1

1. Evaluate `10 + 3 * 2`, `(10 + 3) * 2`, and `7 / 2` in code and verify the outputs.
2. Given `double radius = 7.5;`, compute and print a circle's circumference (`2 * Math.PI * radius`) and area (`Math.PI * Math.pow(radius, 2)`).
3. Simulate flipping a coin using `random.nextBoolean()` and print `"Heads"` or `"Tails"` (preview: or print the boolean directly).

### Exercises: Level 2

1. **Hypotenuse Calculator:** Prompt the user for sides `a` and `b` of a right triangle and compute $c = \sqrt{a^2 + b^2}$ using `Math.sqrt` and `Math.pow`.
2. **Sphere Geometry:** Given user-supplied `radius`, compute surface area ($4 \pi r^2$) and volume ($\frac{4}{3} \pi r^3$), carefully avoiding `4 / 3` integer division (`4.0 / 3.0`).
3. Generate two random numbers between `1` and `20` (inclusive) and print both along with their `Math.max` and `Math.min`.

### Exercises: Level 3

1. Build a **2D Distance Calculator** (`Distance2D.java`) that takes coordinates `(x1, y1)` and `(x2, y2)` and computes $\sqrt{(x_2 - x_1)^2 + (y_2 - y_1)^2}$—you will reuse this exact math for collision detection in Day 24!
2. Extend `ShoppingCartCalculator.java` to support buying **two different items**, applying a coupon dollar amount before tax, and splitting the final bill evenly among `N` friends.

🎉 CONGRATULATIONS ! 🎉

[<< Day 3](../03_Day_User_input_and_scanner/03_user_input_and_scanner.md) | [Day 5 >>](../05_Day_Strings_and_printf/05_strings_and_printf.md)
