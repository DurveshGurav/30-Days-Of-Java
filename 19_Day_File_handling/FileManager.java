import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Day 19 Project: File I/O & Word Guessing (Hangman-style) Game Loader
 * Reads sample files from ../data/ and writes a personal progress log.
 *
 * Compile: javac FileManager.java
 * Run:     java FileManager
 */
public class FileManager {
    public static void main(String[] args) {
        Path notesPath = Path.of("..", "data", "sample_notes.txt");
        Path wordsPath = Path.of("..", "data", "words.txt");
        Path outputPath = Path.of("my_progress.txt");

        System.out.println("=== READING SAMPLE NOTES (BufferedReader) ===");
        readLinesWithBufferedReader(notesPath.toString());

        System.out.println("\n=== WRITING PROGRESS FILE (FileWriter) ===");
        writeProgressFile(outputPath.toString());

        System.out.println("\n=== MINI HANGMAN FROM ../data/words.txt ===");
        playWordGuessFromFile(wordsPath);
    }

    static void readLinesWithBufferedReader(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("  > " + line);
            }
        } catch (IOException e) {
            System.out.println("Could not read file '" + filePath + "': " + e.getMessage());
        }
    }

    static void writeProgressFile(String filePath) {
        // Second argument 'false' overwrites; 'true' appends
        try (FileWriter writer = new FileWriter(filePath, false)) {
            writer.write("30 Days Of Java - Day 19 Log\n");
            writer.write("Completed FileWriter, BufferedReader, and NIO Files!\n");
            System.out.println("Saved progress to: " + filePath);
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }
    }

    static void playWordGuessFromFile(Path wordsPath) {
        ArrayList<String> words = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(wordsPath)) {
                String trimmed = line.trim().toLowerCase();
                if (!trimmed.isEmpty()) {
                    words.add(trimmed);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load words file: " + e.getMessage());
            return;
        }

        if (words.isEmpty()) {
            System.out.println("Word list is empty.");
            return;
        }

        String secret = words.get(new Random().nextInt(words.size()));
        char[] masked = new char[secret.length()];
        for (int i = 0; i < masked.length; i++) {
            masked[i] = '_';
        }

        int wrongGuesses = 0;
        final int maxWrong = 6;
        Scanner scanner = new Scanner(System.in);

        while (wrongGuesses < maxWrong && new String(masked).contains("_")) {
            System.out.println("\nWord: " + String.valueOf(masked).replace("", " ").trim());
            System.out.println("Wrong guesses: " + wrongGuesses + "/" + maxWrong);
            System.out.print("Guess a letter: ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.isEmpty()) continue;

            char letter = input.charAt(0);
            boolean hit = false;
            for (int i = 0; i < secret.length(); i++) {
                if (secret.charAt(i) == letter) {
                    masked[i] = letter;
                    hit = true;
                }
            }

            if (!hit) {
                wrongGuesses++;
                System.out.println("Nope! '" + letter + "' is not in the word.");
            }
        }

        if (!new String(masked).contains("_")) {
            System.out.println("\nYOU WIN! The word was: " + secret);
        } else {
            System.out.println("\nGAME OVER! The word was: " + secret);
        }
        scanner.close();
    }
}
