/**
 * Day 2: Variables, Primitive Types, Reference Types, and Casting
 *
 * Compile: javac VariablesDemo.java
 * Run:     java VariablesDemo
 */
public class VariablesDemo {
    public static void main(String[] args) {
        // Primitive types store raw values directly in memory
        byte smallNumber = 127;                // 8-bit integer (-128 to 127)
        short mediumNumber = 32_000;           // 16-bit integer (underscores improve readability)
        int age = 21;                          // 32-bit integer (most common)
        long worldPopulation = 8_100_000_000L; // 64-bit integer (requires 'L' suffix)

        float gpa = 3.85f;                     // 32-bit decimal (requires 'f' suffix)
        double price = 19.99;                  // 64-bit decimal (default for decimals)

        char grade = 'A';                      // Single 16-bit Unicode character in single quotes
        boolean isStudent = true;              // Logical true or false

        // Reference type: stores a reference (memory address) to an object
        String fullName = "Ada Lovelace";
        String language = "Java";

        // Display variables
        System.out.println("Name: " + fullName);
        System.out.println("Age: " + age + ", Grade: " + grade);
        System.out.println("GPA: " + gpa + ", Price: $" + price);
        System.out.println("Student? " + isStudent + ", Learning: " + language);
        System.out.println("byte=" + smallNumber + ", short=" + mediumNumber + ", long=" + worldPopulation);

        // Widening casting (automatic): smaller type -> larger type
        int wholeScore = 95;
        double decimalScore = wholeScore;
        System.out.println("Widened int to double: " + decimalScore); // 95.0

        // Narrowing casting (manual): larger type -> smaller type (truncates decimals)
        double rawAverage = 89.76;
        int roundedDown = (int) rawAverage;
        System.out.println("Narrowed double to int: " + roundedDown); // 89

        // Constants use 'final' and UPPER_SNAKE_CASE
        final int MAX_LIVES = 3;
        System.out.println("Starting lives: " + MAX_LIVES);
    }
}
