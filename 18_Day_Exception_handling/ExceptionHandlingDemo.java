import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Day 18: Exception Handling (try, catch, finally, throw, throws, Custom Exceptions)
 *
 * Compile: javac ExceptionHandlingDemo.java
 * Run:     java ExceptionHandlingDemo
 */
public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        // try-with-resources automatically closes Scanner even if an exception occurs
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter numerator (integer): ");
            int numerator = scanner.nextInt();

            System.out.print("Enter denominator (integer): ");
            int denominator = scanner.nextInt();

            int quotient = safeDivide(numerator, denominator);
            System.out.println("Result: " + quotient);

            System.out.print("Enter player age (must be >= 13): ");
            int age = scanner.nextInt();
            validatePlayerAge(age);
            System.out.println("Player registered!");

        } catch (InputMismatchException e) {
            System.out.println("Input error: You must enter whole numbers only.");
        } catch (ArithmeticException e) {
            System.out.println("Math error: " + e.getMessage());
        } catch (UnderagePlayerException e) {
            System.out.println("Registration blocked: " + e.getMessage());
        } finally {
            System.out.println("Cleanup complete (finally block always runs).");
        }
    }

    static int safeDivide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Denominator cannot be zero.");
        }
        return a / b;
    }

    static void validatePlayerAge(int age) throws UnderagePlayerException {
        if (age < 13) {
            throw new UnderagePlayerException("Minimum age is 13, got " + age + ".");
        }
    }
}

// Custom checked exception extending Exception
class UnderagePlayerException extends Exception {
    public UnderagePlayerException(String message) {
        super(message);
    }
}
