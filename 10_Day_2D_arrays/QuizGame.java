import java.util.Scanner;

/**
 * Day 10 Project: Console Quiz Game (using 2D Arrays)
 * Also previews 2D grid coordinates used in Tic-Tac-Toe, Sudoku, and Pac-Man.
 *
 * Compile: javac QuizGame.java
 * Run:     java QuizGame
 */
public class QuizGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] questions = {
            "What is the size of an 'int' in Java?",
            "Which keyword is used to inherit from a class?",
            "Which method is the entry point of a Java application?",
            "Which Swing component represents the main application window?",
            "Which data structure grows dynamically in Java?"
        };

        // 2D array: each row holds the 4 multiple-choice options for one question
        String[][] options = {
            {"1. 2 bytes", "2. 4 bytes", "3. 8 bytes", "4. 16 bytes"},
            {"1. implements", "2. inherits", "3. extends", "4. super"},
            {"1. start()", "2. run()", "3. init()", "4. main()"},
            {"1. JPanel", "2. JFrame", "3. Canvas", "4. JButton"},
            {"1. int[]", "2. String", "3. ArrayList", "4. enum"}
        };

        int[] answers = {2, 3, 4, 2, 3};
        int score = 0;

        System.out.println("******************************");
        System.out.println("   WELCOME TO JAVA QUIZ GAME  ");
        System.out.println("******************************");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQ" + (i + 1) + ". " + questions[i]);

            for (String option : options[i]) {
                System.out.println("   " + option);
            }

            System.out.print("Enter your guess (1-4): ");
            int guess = scanner.nextInt();

            if (guess == answers[i]) {
                System.out.println("CORRECT!");
                score++;
            } else {
                System.out.println("WRONG! Correct option was #" + answers[i]);
            }
        }

        System.out.println("\n******************************");
        System.out.printf("FINAL SCORE: %d out of %d (%.0f%%)%n",
                score, questions.length, (score * 100.0) / questions.length);
        System.out.println("******************************");

        scanner.close();
    }
}
