import java.util.Random;
import java.util.Scanner;

/**
 * Day 7 Project: Number Guessing Game
 * Demonstrates while, do-while, for loops, break, and continue.
 *
 * Compile: javac NumberGuessingGame.java
 * Run:     java NumberGuessingGame
 */
public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        final int MIN = 1;
        final int MAX = 100;
        boolean playAgain;

        System.out.println("=== NUMBER GUESSING GAME ===");

        do {
            int secretNumber = random.nextInt(MIN, MAX + 1);
            int attempts = 0;
            int guess = 0;

            System.out.printf("%nI picked a number between %d and %d. Can you guess it?%n", MIN, MAX);

            while (guess != secretNumber) {
                System.out.print("Enter your guess: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid whole number.");
                    scanner.next(); // Discard invalid token
                    continue;
                }

                guess = scanner.nextInt();
                if (guess < MIN || guess > MAX) {
                    System.out.printf("Out of range! Stay between %d and %d.%n", MIN, MAX);
                    continue;
                }

                attempts++;

                if (guess < secretNumber) {
                    System.out.println("TOO LOW! Try again.");
                } else if (guess > secretNumber) {
                    System.out.println("TOO HIGH! Try again.");
                } else {
                    System.out.printf("CORRECT! The number was %d. You won in %d attempts!%n",
                            secretNumber, attempts);
                }
            }

            // Simple for-loop celebration bar
            for (int i = 0; i < 20; i++) {
                System.out.print("*");
            }
            System.out.println();

            System.out.print("Play again? (yes/no): ");
            String answer = scanner.next().trim().toLowerCase();
            playAgain = answer.equals("yes") || answer.equals("y");
        } while (playAgain);

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
