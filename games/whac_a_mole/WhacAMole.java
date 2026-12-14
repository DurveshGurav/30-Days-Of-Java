import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 * Day 25 Game: Mario-style Whac-A-Mole
 * Uses a 3x3 JButton grid, procedural vector ImageIcons (no external PNGs needed),
 * and dual Swing Timers for mole/plant spawning and a 30-second countdown.
 */
public class WhacAMole {
    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 680;

    private final JFrame frame = new JFrame("Mario: Whac-A-Mole");
    private final JLabel textLabel = new JLabel();
    private final JPanel textPanel = new JPanel();
    private final JPanel boardPanel = new JPanel();
    private final JButton restartButton = new JButton("Restart Game");

    private final JButton[] board = new JButton[9];
    private final ImageIcon moleIcon;
    private final ImageIcon plantIcon;

    private JButton currMoleTile;
    private JButton currPlantTile;

    private final Random random = new Random();
    private Timer setMoleTimer;
    private Timer setPlantTimer;
    private Timer countdownTimer;

    private int score = 0;
    private int highScore = 0;
    private int timeLeft = 30;
    private boolean gameOver = false;

    public WhacAMole() {
        moleIcon = createMoleIcon(120, 120);
        plantIcon = createPlantIcon(120, 120);

        frame.setSize(BOARD_WIDTH, BOARD_HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textLabel.setFont(new Font("Arial", Font.BOLD, 30));
        textLabel.setHorizontalAlignment(SwingConstants.CENTER);
        textLabel.setOpaque(true);
        textLabel.setBackground(new Color(30, 41, 59));
        textLabel.setForeground(Color.WHITE);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel, BorderLayout.CENTER);
        frame.add(textPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3, 3, 6, 6));
        boardPanel.setBackground(new Color(34, 139, 34));
        frame.add(boardPanel, BorderLayout.CENTER);

        for (int i = 0; i < 9; i++) {
            JButton tile = new JButton();
            board[i] = tile;
            tile.setFocusable(false);
            tile.setBackground(new Color(101, 67, 33)); // Soil hole color
            tile.setOpaque(true);

            tile.addActionListener(e -> {
                if (gameOver) {
                    return;
                }
                JButton clicked = (JButton) e.getSource();
                if (clicked == currMoleTile) {
                    score += 10;
                    if (score > highScore) {
                        highScore = score;
                    }
                    // Immediately clear hit mole so player cannot double-click the same spawn
                    currMoleTile.setIcon(null);
                    currMoleTile = null;
                    updateHeader();
                } else if (clicked == currPlantTile) {
                    endGame("Game Over! Hit Piranha Plant!");
                }
            });

            boardPanel.add(tile);
        }

        restartButton.setFont(new Font("Arial", Font.BOLD, 18));
        restartButton.setFocusable(false);
        restartButton.addActionListener(e -> resetGame());
        frame.add(restartButton, BorderLayout.SOUTH);

        setupTimers();
        updateHeader();
        frame.setVisible(true);
    }

    private void setupTimers() {
        setMoleTimer = new Timer(950, e -> {
            if (currMoleTile != null) {
                currMoleTile.setIcon(null);
                currMoleTile = null;
            }
            int num = random.nextInt(9);
            JButton tile = board[num];
            if (currPlantTile == tile) {
                return;
            }
            currMoleTile = tile;
            currMoleTile.setIcon(moleIcon);
        });

        setPlantTimer = new Timer(1300, e -> {
            if (currPlantTile != null) {
                currPlantTile.setIcon(null);
                currPlantTile = null;
            }
            int num = random.nextInt(9);
            JButton tile = board[num];
            if (currMoleTile == tile) {
                return;
            }
            currPlantTile = tile;
            currPlantTile.setIcon(plantIcon);
        });

        countdownTimer = new Timer(1000, e -> {
            timeLeft--;
            if (timeLeft <= 0) {
                timeLeft = 0;
                endGame("Time's Up!");
            } else {
                updateHeader();
            }
        });

        setMoleTimer.start();
        setPlantTimer.start();
        countdownTimer.start();
    }

    private void updateHeader() {
        textLabel.setText(String.format("Score: %d  |  Time: %ds  |  Best: %d", score, timeLeft, highScore));
    }

    private void endGame(String reason) {
        gameOver = true;
        setMoleTimer.stop();
        setPlantTimer.stop();
        countdownTimer.stop();
        textLabel.setText(reason + " Score: " + score);
        for (JButton tile : board) {
            tile.setEnabled(false);
        }
    }

    private void resetGame() {
        setMoleTimer.stop();
        setPlantTimer.stop();
        countdownTimer.stop();

        score = 0;
        timeLeft = 30;
        gameOver = false;
        currMoleTile = null;
        currPlantTile = null;

        for (JButton tile : board) {
            tile.setIcon(null);
            tile.setEnabled(true);
        }

        updateHeader();
        setMoleTimer.start();
        setPlantTimer.start();
        countdownTimer.start();
    }

    /**
     * Draws a cute Monty Mole sprite into an ImageIcon using Graphics2D.
     */
    private static ImageIcon createMoleIcon(int w, int h) {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Body
        g.setColor(new Color(141, 85, 36));
        g.fillOval(16, 20, w - 32, h - 28);
        // Snout
        g.setColor(new Color(245, 203, 167));
        g.fillOval(32, 54, w - 64, 38);
        // Nose
        g.setColor(new Color(217, 70, 70));
        g.fillOval(w / 2 - 10, 56, 20, 14);
        // Eyes
        g.setColor(Color.WHITE);
        g.fillOval(36, 36, 18, 20);
        g.fillOval(w - 54, 36, 18, 20);
        g.setColor(Color.BLACK);
        g.fillOval(42, 42, 8, 10);
        g.fillOval(w - 48, 42, 8, 10);

        g.dispose();
        return new ImageIcon(img);
    }

    /**
     * Draws a Piranha Plant hazard sprite into an ImageIcon using Graphics2D.
     */
    private static ImageIcon createPlantIcon(int w, int h) {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Stem
        g.setColor(new Color(34, 197, 94));
        g.fillRect(w / 2 - 10, 65, 20, 45);
        // Red head
        g.setColor(new Color(220, 38, 38));
        g.fillOval(22, 16, w - 44, 62);
        // White spots
        g.setColor(Color.WHITE);
        g.fillOval(34, 26, 12, 12);
        g.fillOval(w - 48, 28, 12, 12);
        g.fillOval(w / 2 - 6, 18, 10, 10);
        // Teeth/mouth line
        g.setColor(Color.WHITE);
        g.fillPolygon(new int[]{34, 46, 58, 70, 82}, new int[]{58, 48, 58, 48, 58}, 5);

        g.dispose();
        return new ImageIcon(img);
    }
}
