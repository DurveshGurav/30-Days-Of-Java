import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Day 22: Custom 2D Painting with paintComponent & Graphics2D
 * Draws a tile grid, procedural Pac-Man sprite, Ghost sprite, and HUD text.
 *
 * Compile: javac GraphicsPlayground.java
 * Run:     java GraphicsPlayground
 */
public class GraphicsPlayground extends JPanel {
    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 400;
    private static final int TILE_SIZE = 40;

    public GraphicsPlayground() {
        setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Always clear previous frame first
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Draw subtle grid lines (helps visualize tile coordinates)
        g2.setColor(new Color(35, 35, 50));
        for (int x = 0; x <= BOARD_WIDTH; x += TILE_SIZE) {
            g2.drawLine(x, 0, x, BOARD_HEIGHT);
        }
        for (int y = 0; y <= BOARD_HEIGHT; y += TILE_SIZE) {
            g2.drawLine(0, y, BOARD_WIDTH, y);
        }

        // 2. Draw blue maze wall blocks
        g2.setColor(new Color(33, 85, 205));
        g2.fillRoundRect(40, 80, 200, 40, 12, 12);
        g2.fillRoundRect(360, 80, 200, 40, 12, 12);

        // 3. Draw food pellets
        g2.setColor(new Color(255, 224, 178));
        for (int col = 3; col <= 11; col++) {
            g2.fillOval(col * TILE_SIZE + 16, 200 + 16, 8, 8);
        }

        // 4. Draw procedural Pac-Man (yellow arc with open mouth)
        g2.setColor(Color.YELLOW);
        g2.fillArc(120, 185, 50, 50, 35, 290);

        // 5. Draw procedural Red Ghost
        drawGhost(g2, 420, 185, Color.RED);

        // 6. Draw crisp HUD text
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("2D CANVAS READY - TILE SIZE: " + TILE_SIZE + "px", 20, 35);
    }

    private void drawGhost(Graphics2D g2, int x, int y, Color bodyColor) {
        g2.setColor(bodyColor);
        g2.fillArc(x, y, 48, 48, 0, 180);     // Rounded head
        g2.fillRect(x, y + 24, 48, 22);       // Torso
        // Eyes
        g2.setColor(Color.WHITE);
        g2.fillOval(x + 10, y + 12, 11, 14);
        g2.fillOval(x + 27, y + 12, 11, 14);
        g2.setColor(Color.BLUE);
        g2.fillOval(x + 14, y + 16, 5, 6);
        g2.fillOval(x + 31, y + 16, 5, 6);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Day 22 - Custom 2D Painting");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(new GraphicsPlayground());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
