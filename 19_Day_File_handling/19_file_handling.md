<div align="center">
  <h1>30 Days Of Java: Day 19 - File I/O (Reading & Writing Files)</h1>
  <sub>Persisting game scores and loading word banks using <code>FileWriter</code>, <code>BufferedReader</code>, and <code>java.nio.file.Files</code>.</sub>
</div>

[<< Day 18](../18_Day_Exception_handling/18_exception_handling.md) | [Day 20 >>](../20_Day_Audio_timers_and_threads/20_audio_timers_and_threads.md)

- [📘 Day 19](#-day-19)
  - [Why File Handling Matters](#why-file-handling-matters)
  - [Writing Files (`FileWriter`)](#writing-files-filewriter)
  - [Reading Files (`BufferedReader` & `Scanner`)](#reading-files-bufferedreader--scanner)
  - [Modern NIO Shortcut (`java.nio.file.Files`)](#modern-nio-shortcut-javaniofilefiles)
  - [Project: Word Guessing Game Loader](#project-word-guessing-game-loader)
  - [💻 Exercises - Day 19](#-exercises---day-19)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 19

## Why File Handling Matters

Variables disappear when your program exits. **File I/O** lets your programs persist high scores, load Hangman word lists, read CSV tables, and save user settings.

This repo includes ready-to-use sample files in [`../data/`](../data):
- [`sample_notes.txt`](../data/sample_notes.txt)
- [`words.txt`](../data/words.txt)
- [`scores.csv`](../data/scores.csv)

---

## Writing Files (`FileWriter`)

Always wrap `FileWriter` in `try-with-resources` and handle `IOException`:

```java
try (FileWriter writer = new FileWriter("scores.txt", true)) { // true = append
    writer.write("Player1,250\n");
} catch (IOException e) {
    System.out.println("Write failed: " + e.getMessage());
}
```

---

## Reading Files (`BufferedReader` & `Scanner`)

`BufferedReader` reads text efficiently line-by-line:

```java
try (BufferedReader reader = new BufferedReader(new FileReader("../data/sample_notes.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
} catch (IOException e) {
    System.out.println("Read failed: " + e.getMessage());
}
```

---

## Modern NIO Shortcut (`java.nio.file.Files`)

Since Java 11, `Files.readString`, `Files.readAllLines`, and `Files.writeString` handle small/medium files in a single line:

```java
Path path = Path.of("..", "data", "words.txt");
List<String> words = Files.readAllLines(path);
```

---

## Project: Word Guessing Game Loader

Compile and run [`FileManager.java`](./FileManager.java) from inside `19_Day_File_handling/` (so the relative path `../data/` resolves cleanly):

```shell
cd 19_Day_File_handling
javac FileManager.java
java FileManager
```

---

🌕 Day 19 complete! Your Java apps can now load real data files and save state across runs.

## 💻 Exercises - Day 19

### Exercises: Level 1

1. Read [`../data/sample_notes.txt`](../data/sample_notes.txt) and print the total number of lines and words.
2. Create a file `diary.txt` and write 3 lines of your own text to it using `FileWriter`.

### Exercises: Level 2

1. Read [`../data/scores.csv`](../data/scores.csv), split each line on `","`, skip the header row, and print the player with the highest score.
2. Append a new player's score to `scores.csv` (or a copy of it) from `Scanner` input.

### Exercises: Level 3

1. Build a **High Score Leaderboard Manager** that reads existing scores from a file, inserts a new score, sorts descending, and writes the top 5 back to disk.
2. Enhance the Hangman loader in `FileManager.java` to track already-guessed letters in a `HashSet<Character>` and draw progressive ASCII gallows stages.

🎉 CONGRATULATIONS ! 🎉

[<< Day 18](../18_Day_Exception_handling/18_exception_handling.md) | [Day 20 >>](../20_Day_Audio_timers_and_threads/20_audio_timers_and_threads.md)
