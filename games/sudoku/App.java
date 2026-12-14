import javax.swing.SwingUtilities;

/**
 * Launcher for Day 28 Game: Sudoku
 *
 * Compile: javac *.java
 * Run:     java App
 */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Sudoku::new);
    }
}
