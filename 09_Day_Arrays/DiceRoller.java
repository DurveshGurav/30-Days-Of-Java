import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 * Day 9 Project: ASCII Dice Roller + 1D Arrays & Varargs Demo
 *
 * Compile: javac DiceRoller.java
 * Run:     java DiceRoller
 */
public class DiceRoller {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== JAVA DICE ROLLER ===");
        System.out.print("How many dice do you want to roll? ");
        int numDice = scanner.nextInt();

        if (numDice <= 0) {
            System.out.println("Number of dice must be at least 1.");
            scanner.close();
            return;
        }

        // Store all rolled values in a fixed-size 1D array
        int[] rolls = new int[numDice];

        for (int i = 0; i < numDice; i++) {
            int roll = random.nextInt(1, 7);
            rolls[i] = roll;
            printDieFace(roll);
        }

        // Sort a copy to demonstrate java.util.Arrays utilities
        int[] sortedRolls = Arrays.copyOf(rolls, rolls.length);
        Arrays.sort(sortedRolls);

        System.out.println("Rolls:        " + Arrays.toString(rolls));
        System.out.println("Sorted rolls: " + Arrays.toString(sortedRolls));
        System.out.println("Total sum:    " + sumAll(rolls));

        scanner.close();
    }

    static void printDieFace(int roll) {
        String face = switch (roll) {
            case 1 -> """
                     -------
                    |       |
                    |   ●   |
                    |       |
                     -------
                    """;
            case 2 -> """
                     -------
                    | ●     |
                    |       |
                    |     ● |
                     -------
                    """;
            case 3 -> """
                     -------
                    | ●     |
                    |   ●   |
                    |     ● |
                     -------
                    """;
            case 4 -> """
                     -------
                    | ●   ● |
                    |       |
                    | ●   ● |
                     -------
                    """;
            case 5 -> """
                     -------
                    | ●   ● |
                    |   ●   |
                    | ●   ● |
                     -------
                    """;
            case 6 -> """
                     -------
                    | ●   ● |
                    | ●   ● |
                    | ●   ● |
                     -------
                    """;
            default -> "Invalid die";
        };
        System.out.print(face);
    }

    // Varargs (...) accepts either comma-separated ints or an int[] array
    static int sumAll(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
}
