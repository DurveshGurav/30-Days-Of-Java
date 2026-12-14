import java.util.Scanner;

/**
 * Day 3 Project: Mad Libs Console Game
 * Demonstrates reading strings, integers, and doubles safely with Scanner.
 *
 * Compile: javac MadLibsGame.java
 * Run:     java MadLibsGame
 */
public class MadLibsGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MAD LIBS GAME ===");

        System.out.print("Enter an adjective (description): ");
        String adjective1 = scanner.nextLine();

        System.out.print("Enter a noun (animal or person): ");
        String noun1 = scanner.nextLine();

        System.out.print("Enter another adjective: ");
        String adjective2 = scanner.nextLine();

        System.out.print("Enter a verb ending in -ing: ");
        String verb1 = scanner.nextLine();

        System.out.print("Enter a number: ");
        int count = scanner.nextInt();
        scanner.nextLine(); // Clear leftover newline character from input buffer

        System.out.print("Enter one final adjective: ");
        String adjective3 = scanner.nextLine();

        System.out.println("\n--- YOUR STORY ---");
        System.out.println("Today I went to a " + adjective1 + " arcade.");
        System.out.println("In the corner, I spotted " + count + " " + noun1 + "(s)!");
        System.out.println("The " + noun1 + " was " + adjective2 + " and kept " + verb1 + " at the high score screen.");
        System.out.println("I felt " + adjective3 + " watching it happen!");

        scanner.close();
    }
}
