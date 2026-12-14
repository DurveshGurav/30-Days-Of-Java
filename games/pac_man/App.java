import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Launcher for Day 29 Capstone Game: Pac-Man
 *
 * Compile: javac *.java
 * Run:     java App
 */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            int rowCount = 21;
            int columnCount = 19;
            int tileSize = 32;
            int boardWidth = columnCount * tileSize;
            int boardHeight = rowCount * tileSize;

            JFrame frame = new JFrame("Pac-Man");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);

            PacMan pacManGame = new PacMan(rowCount, columnCount, tileSize, boardWidth, boardHeight);
            frame.add(pacManGame);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            pacManGame.requestFocusInWindow();
        });
    }
}
