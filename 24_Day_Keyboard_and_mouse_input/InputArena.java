import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 * Day 24: Keyboard Input (KeyListener), Mouse Clicks, and AABB Collision Detection
 * Move the player square with Arrow Keys or WASD to collect the gold coin!
 * Click anywhere to teleport the coin to your mouse cursor.
 *
 * Compile: javac InputArena.java
 * Run:     java InputArena
 */
public class InputArena extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 600;
    private static final int HEIGHT = 450;

    private int playerX = 60;
    private int playerY = 200;
    private final int playerSize = 36;
    private int velX = 0;
    private int velY = 0;
    private final int speed = 5;

    private int coinX = 400;
    private int coinY = 200;
    private final int coinSize = 24;

    private int score = 0;
    private final Random random = new Random();

    public InputArena() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(20, 24, 36));
        setFocusable(true);
        addKeyListener(this);

        // MouseAdapter lets us override only mousePressed without empty unused methods
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                coinX = Math.min(WIDTH - coinSize, Math.max(0, e.getX() - coinSize / 2));
                coinY = Math.min(HEIGHT - coinSize, Math.max(0, e.getY() - coinSize / 2));
                repaint();
            }
        });

        new Timer(16, this).start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move and clamp inside arena bounds
        playerX = Math.max(0, Math.min(WIDTH - playerSize, playerX + velX));
        playerY = Math.max(0, Math.min(HEIGHT - playerSize, playerY + velY));

        // AABB Collision Detection using java.awt.Rectangle
        Rectangle playerBox = new Rectangle(playerX, playerY, playerSize, playerSize);
        Rectangle coinBox = new Rectangle(coinX, coinY, coinSize, coinSize);

        if (playerBox.intersects(coinBox)) {
            score += 10;
            coinX = random.nextInt(WIDTH - coinSize);
            coinY = random.nextInt(HEIGHT - coinSize);
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Coin
        g2.setColor(new Color(250, 204, 21));
        g2.fillOval(coinX, coinY, coinSize, coinSize);

        // Player
        g2.setColor(new Color(52, 211, 153));
        g2.fillRoundRect(playerX, playerY, playerSize, playerSize, 8, 8);

        // HUD
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Score: " + score + "  |  Move: WASD / Arrows  |  Click: Place Coin", 16, 28);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP, KeyEvent.VK_W -> { velX = 0; velY = -speed; }
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> { velX = 0; velY = speed; }
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> { velX = -speed; velY = 0; }
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> { velX = speed; velY = 0; }
            case KeyEvent.VK_SPACE -> { velX = 0; velY = 0; }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Stop movement when directional keys are released
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_UP || code == KeyEvent.VK_DOWN
                || code == KeyEvent.VK_W || code == KeyEvent.VK_S) {
            velY = 0;
        }
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_RIGHT
                || code == KeyEvent.VK_A || code == KeyEvent.VK_D) {
            velX = 0;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Unused, required by KeyListener interface
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Day 24 - Keyboard, Mouse & Collision");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            InputArena arena = new InputArena();
            frame.add(arena);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            arena.requestFocusInWindow(); // Ensures panel receives key events immediately
        });
    }
}
