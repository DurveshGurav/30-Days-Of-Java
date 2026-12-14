import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Launcher for Day 27 Game: Snake
 *
 * Compile: javac *.java
 * Run:     java App
 */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int boardWidth = 600;
            int boardHeight = 600;

            JFrame frame = new JFrame("Snake");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);

            SnakeGame snakeGame = new SnakeGame(boardWidth, boardHeight);
            frame.add(snakeGame);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            snakeGame.requestFocusInWindow();
        });
    }
}
