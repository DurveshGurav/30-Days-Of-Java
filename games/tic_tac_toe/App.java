import javax.swing.SwingUtilities;

/**
 * Launcher for Day 26 Game: Tic-Tac-Toe
 *
 * Compile: javac *.java
 * Run:     java App
 */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TicTacToe::new);
    }
}
