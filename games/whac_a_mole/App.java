import javax.swing.SwingUtilities;

/**
 * Launcher for Day 25 Game: Whac-A-Mole
 *
 * Compile: javac *.java
 * Run:     java App
 */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(WhacAMole::new);
    }
}
