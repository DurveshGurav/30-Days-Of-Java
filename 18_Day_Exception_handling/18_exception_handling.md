<div align="center">
  <h1>30 Days Of Java: Day 18 - Exception Handling</h1>
  <sub>Preventing crashes with <code>try</code>, <code>catch</code>, <code>finally</code>, <code>try-with-resources</code>, and custom exceptions.</sub>
</div>

[<< Day 17](../17_Day_Enums_and_slot_machine/17_enums_and_slot_machine.md) | [Day 19 >>](../19_Day_File_handling/19_file_handling.md)

- [📘 Day 18](#-day-18)
  - [Errors vs. Exceptions](#errors-vs-exceptions)
  - [Checked vs. Unchecked Exceptions](#checked-vs-unchecked-exceptions)
  - [`try`, `catch`, and `finally`](#try-catch-and-finally)
  - [`try-with-resources`](#try-with-resources)
  - [`throw`, `throws`, and Custom Exceptions](#throw-throws-and-custom-exceptions)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 18](#-exercises---day-18)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 18

## Errors vs. Exceptions

- **`Error`** (e.g., `OutOfMemoryError`, `StackOverflowError`): severe JVM-level failures your code cannot normally recover from.
- **`Exception`**: unexpected runtime situations your program **can** handle gracefully (bad user input, dividing by zero, missing files, disconnected network).

---

## Checked vs. Unchecked Exceptions

- **Unchecked (`RuntimeException` subclasses):** Checked at runtime, not forced by the compiler (e.g., `ArithmeticException`, `NullPointerException`, `ArrayIndexOutOfBoundsException`, `InputMismatchException`).
- **Checked (`Exception` subclasses):** The compiler **forces** you to handle them with `try/catch` or declare `throws` (e.g., `IOException`, `FileNotFoundException`).

---

## `try`, `catch`, and `finally`

Wrap risky code in `try`, handle specific failures in `catch` blocks (most specific first!), and put cleanup logic in `finally`:

```java
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Cannot divide by zero!");
} catch (Exception e) {
    System.out.println("Unexpected error: " + e.getMessage());
} finally {
    System.out.println("Always runs!");
}
```

---

## `try-with-resources`

Any resource implementing `AutoCloseable` (like `Scanner`, `FileWriter`, `BufferedReader`) can be declared inside `try (...)` so Java closes it automatically when the block ends:

```java
try (Scanner sc = new Scanner(System.in)) {
    int n = sc.nextInt();
}
```

---

## `throw`, `throws`, and Custom Exceptions

- **`throw`**: raises an exception object immediately (`throw new IllegalArgumentException("Bad value");`).
- **`throws`**: declares in a method signature that the caller must handle a checked exception.
- **Custom exception:** Extend `Exception` (checked) or `RuntimeException` (unchecked) to express domain errors clearly (`InsufficientFundsException`).

---

## Runnable Example

Compile and run [`ExceptionHandlingDemo.java`](./ExceptionHandlingDemo.java):

```shell
cd 18_Day_Exception_handling
javac ExceptionHandlingDemo.java
java ExceptionHandlingDemo
```

---

🌕 Day 18 complete! Resilient software handles bad input without crashing.

## 💻 Exercises - Day 18

### Exercises: Level 1

1. Write a safe integer reader loop that catches `InputMismatchException` and keeps prompting until the user enters a valid `int`.
2. Deliberately access `arr[10]` on a 3-element array inside `try/catch (ArrayIndexOutOfBoundsException e)` and print a friendly message.

### Exercises: Level 2

1. Create a `getValidMenuChoice(int min, int max)` helper method that rejects non-integers and out-of-range numbers cleanly.
2. Create a custom `InsufficientFundsException` and throw it inside a `BankAccount.withdraw(double amount)` method.

### Exercises: Level 3

1. Build a `SafeCalculator` that supports `+`, `-`, `*`, `/` in a loop, catching `InputMismatchException`, `ArithmeticException`, and a custom `InvalidOperatorException`.
2. Wrap `Double.parseDouble` in a utility method `parseDoubleOrDefault(String input, double fallback)` that returns `fallback` on `NumberFormatException`.

🎉 CONGRATULATIONS ! 🎉

[<< Day 17](../17_Day_Enums_and_slot_machine/17_enums_and_slot_machine.md) | [Day 19 >>](../19_Day_File_handling/19_file_handling.md)
