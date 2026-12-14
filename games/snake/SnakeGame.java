import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Day 27 Game: Snake
 * Uses Tile objects, an ArrayList<Tile> body, a Swing Timer tick loop, and KeyListener controls.
 */
public class SnakeGame extends JPanel implements ActionListener, KeyListener {

    private static class Tile {
        int x;
        int y;

        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    private final int boardWidth;
    private final int boardHeight;
    private final int tileSize = 25;

    private Tile snakeHead;
    private ArrayList<Tile> snakeBody;
    private Tile food;
    private final Random random = new Random();

    private int velocityX;
    private int velocityY;
    private boolean directionChangedThisTick = false;
    private boolean gameOver = false;
    private int highScore = 0;

    private final Timer gameLoop;

    public SnakeGame(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;

        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        initGame();
        gameLoop = new Timer(100, this); // 10 grid steps per second
        gameLoop.start();
    }

    private void initGame() {
        snakeHead = new Tile(5, 5);
        snakeBody = new ArrayList<>();
        food = new Tile(10, 10);
        placeFood();

        velocityX = 1; // Start moving right
        velocityY = 0;
        directionChangedThisTick = false;
        gameOver = false;
    }

    private void placeFood() {
        int cols = boardWidth / tileSize;
        int rows = boardHeight / tileSize;

        while (true) {
            int fx = random.nextInt(cols);
            int fy = random.nextInt(rows);
            boolean onSnake = (fx == snakeHead.x && fy == snakeHead.y);
            if (!onSnake) {
                for (Tile part : snakeBody) {
                    if (part.x == fx && part.y == fy) {
                        onSnake = true;
                        break;
                    }
                }
            }
            if (!onSnake) {
                food.x = fx;
                food.y = fy;
                return;
            }
        }
    }

    private boolean collision(Tile a, Tile b) {
        return a.x == b.x && a.y == b.y;
    }

    private void move() {
        // Eat food before moving segments so tail grows cleanly
        if (collision(snakeHead, food)) {
            snakeBody.add(new Tile(food.x, food.y));
            if (snakeBody.size() > highScore) {
                highScore = snakeBody.size();
            }
            placeFood();
        }

        // Shift body segments from tail toward head
        for (int i = snakeBody.size() - 1; i >= 0; i--) {
            Tile part = snakeBody.get(i);
            if (i == 0) {
                part.x = snakeHead.x;
                part.y = snakeHead.y;
            } else {
                Tile prev = snakeBody.get(i - 1);
                part.x = prev.x;
                part.y = prev.y;
            }
        }

        // Advance snake head
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        // Check self-collision
        for (Tile part : snakeBody) {
            if (collision(snakeHead, part)) {
                gameOver = true;
                return;
            }
        }

        // Check wall collision
        int maxCols = boardWidth / tileSize;
        int maxRows = boardHeight / tileSize;
        if (snakeHead.x < 0 || snakeHead.x >= maxCols || snakeHead.y < 0 || snakeHead.y >= maxRows) {
            gameOver = true;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw((Graphics2D) g);
    }

    private void draw(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Subtle grid
        g2.setColor(new Color(28, 28, 36));
        for (int i = 0; i < boardWidth / tileSize; i++) {
            g2.drawLine(i * tileSize, 0, i * tileSize, boardHeight);
            g2.drawLine(0, i * tileSize, boardWidth, i * tileSize);
        }

        // Food apple
        g2.setColor(new Color(239, 68, 68));
        g2.fillOval(food.x * tileSize + 2, food.y * tileSize + 2, tileSize - 4, tileSize - 4);

        // Snake head
        g2.setColor(new Color(34, 197, 94));
        g2.fill3DRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize, true);

        // Snake body
        g2.setColor(new Color(22, 163, 74));
        for (Tile part : snakeBody) {
            g2.fill3DRect(part.x * tileSize, part.y * tileSize, tileSize, tileSize, true);
        }

        // Score HUD
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        if (gameOver) {
            g2.setColor(new Color(248, 113, 113));
            g2.drawString("GAME OVER! Score: " + snakeBody.size()
                    + "  |  Best: " + highScore + "  |  Press R or SPACE to restart", 16, 24);
        } else {
            g2.setColor(Color.WHITE);
            g2.drawString("Score: " + snakeBody.size() + "  |  Best: " + highScore, 16, 24);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            move();
            directionChangedThisTick = false;
        } else {
            gameLoop.stop();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (gameOver && (key == KeyEvent.VK_R || key == KeyEvent.VK_SPACE)) {
            initGame();
            gameLoop.start();
            repaint();
            return;
        }

        if (directionChangedThisTick) {
            return; // Ignore rapid double-taps within the same tick
        }

        if ((key == KeyEvent.VK_UP || key == KeyEvent.VK_W) && velocityY != 1) {
            velocityX = 0;
            velocityY = -1;
            directionChangedThisTick = true;
        } else if ((key == KeyEvent.VK_DOWN || key == KeyEvent.VK_S) && velocityY != -1) {
            velocityX = 0;
            velocityY = 1;
            directionChangedThisTick = true;
        } else if ((key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) && velocityX != 1) {
            velocityX = -1;
            velocityY = 0;
            directionChangedThisTick = true;
        } else if ((key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) && velocityX != -1) {
            velocityX = 1;
            velocityY = 0;
            directionChangedThisTick = true;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
