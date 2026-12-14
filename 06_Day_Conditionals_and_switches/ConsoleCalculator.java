import java.util.Scanner;

/**
 * Day 6 Project: Console Calculator (Enhanced Switch + Conditionals + Ternary)
 *
 * Compile: javac ConsoleCalculator.java
 * Run:     java ConsoleCalculator
 */
public class ConsoleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== JAVA CONSOLE CALCULATOR ===");
        System.out.print("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter an operator (+, -, *, /, ^): ");
        char operator = scanner.next().charAt(0);

        System.out.print("Enter the second number: ");
        double num2 = scanner.nextDouble();

        boolean validOperation = true;
        double result = 0;

        // Enhanced switch (Java 14+): arrow syntax prevents accidental fall-through
        switch (operator) {
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if (num2 == 0) {
                    System.out.println("Error: Cannot divide by zero!");
                    validOperation = false;
                } else {
                    result = num1 / num2;
                }
            }
            case '^' -> result = Math.pow(num1, num2);
            default -> {
                System.out.println("Error: Unsupported operator '" + operator + "'.");
                validOperation = false;
            }
        }

        if (validOperation) {
            // Ternary operator example for sign label
            String signLabel = (result >= 0) ? "Positive/Zero" : "Negative";
            System.out.printf("Result: %.2f %c %.2f = %.4f (%s)%n", num1, operator, num2, result, signLabel);
        }

        scanner.close();
    }
}
