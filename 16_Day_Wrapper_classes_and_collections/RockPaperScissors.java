import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

/**
 * Day 16 Project: Rock Paper Scissors + Wrapper Classes, ArrayList & HashMap
 *
 * Compile: javac RockPaperScissors.java
 * Run:     java RockPaperScissors
 */
public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Resizable ArrayList storing valid moves
        ArrayList<String> choices = new ArrayList<>();
        choices.add("rock");
        choices.add("paper");
        choices.add("scissors");

        // HashMap tracking wins/losses/ties using Integer wrapper objects (autoboxing)
        HashMap<String, Integer> stats = new HashMap<>();
        stats.put("wins", 0);
        stats.put("losses", 0);
        stats.put("ties", 0);

        ArrayList<String> roundHistory = new ArrayList<>();
        String playAgain = "yes";

        System.out.println("=== ROCK PAPER SCISSORS ===");

        do {
            System.out.print("\nEnter your move (rock, paper, scissors): ");
            String playerMove = scanner.nextLine().trim().toLowerCase();

            if (!choices.contains(playerMove)) {
                System.out.println("Invalid choice! Try rock, paper, or scissors.");
                continue;
            }

            String computerMove = choices.get(random.nextInt(choices.size()));
            System.out.println("Computer chose: " + computerMove);

            String outcome;
            if (playerMove.equals(computerMove)) {
                outcome = "TIE";
                stats.put("ties", stats.get("ties") + 1);
                System.out.println("It's a tie!");
            } else if ((playerMove.equals("rock") && computerMove.equals("scissors"))
                    || (playerMove.equals("paper") && computerMove.equals("rock"))
                    || (playerMove.equals("scissors") && computerMove.equals("paper"))) {
                outcome = "WIN";
                stats.put("wins", stats.get("wins") + 1);
                System.out.println("You win this round!");
            } else {
                outcome = "LOSS";
                stats.put("losses", stats.get("losses") + 1);
                System.out.println("You lose this round!");
            }

            roundHistory.add(playerMove + " vs " + computerMove + " -> " + outcome);

            System.out.print("Play again? (yes/no): ");
            playAgain = scanner.nextLine().trim().toLowerCase();
        } while (playAgain.equals("yes") || playAgain.equals("y"));

        System.out.println("\n=== MATCH SUMMARY ===");
        System.out.println("Stats: " + stats);
        for (int i = 0; i < roundHistory.size(); i++) {
            System.out.println("Round " + (i + 1) + ": " + roundHistory.get(i));
        }

        scanner.close();
    }
}
