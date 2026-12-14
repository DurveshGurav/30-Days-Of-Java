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
import java.util.HashSet;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Day 29 Capstone Game: Pac-Man
 * Features ASCII tile-map loading, HashSet entity pools, AABB wall collision rollback,
 * tunnel wraparound, animated procedural Pac-Man & Ghosts, ghost AI, lives, and scoring.
 */
public class PacMan extends JPanel implements ActionListener, KeyListener {

    private class Block {
        int x;
        int y;
        final int width;
        final int height;
        final int startX;
        final int startY;
        final Color color;

        char direction = 'U'; // U, D, L, R
        int velocityX = 0;
        int velocityY = 0;

        Block(int x, int y, int width, int height, Color color) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.startX = x;
            this.startY = y;
            this.color = color;
        }

        void updateDirection(char newDirection) {
            char prevDirection = this.direction;
            this.direction = newDirection;
            updateVelocity();
            this.x += this.velocityX;
            this.y += this.velocityY;

            // Cancel turn if it immediately hits a maze wall
            for (Block wall : walls) {
                if (collision(this, wall)) {
                    this.x -= this.velocityX;
                    this.y -= this.velocityY;
                    this.direction = prevDirection;
                    updateVelocity();
                    return;
                }
            }
        }

        void updateVelocity() {
            int speed = tileSize / 4; // 8 px per tick (divides 32 cleanly!)
            switch (this.direction) {
                case 'U' -> { velocityX = 0; velocityY = -speed; }
                case 'D' -> { velocityX = 0; velocityY = speed; }
                case 'L' -> { velocityX = -speed; velocityY = 0; }
                case 'R' -> { velocityX = speed; velocityY = 0; }
            }
        }

        void reset() {
            this.x = this.startX;
            this.y = this.startY;
            this.velocityX = 0;
            this.velocityY = 0;
        }
    }

    private final int rowCount;
    private final int columnCount;
    private final int tileSize;
    private final int boardWidth;
    private final int boardHeight;

    // X = wall, O = empty, P = Pac-Man, ' ' = pellet, b/o/p/r = ghosts
    private final String[] tileMap = {
        "XXXXXXXXXXXXXXXXXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X                 X",
        "X XX X XXXXX X XX X",
        "X    X       X    X",
        "XXXX XXXX XXXX XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXrXX X XXXX",
        "O       bpo       O",
        "XXXX X XXXXX X XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXXXX X XXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X  X     P     X  X",
        "XX X X XXXXX X X XX",
        "X    X   X   X    X",
        "X XXXXXX X XXXXXX X",
        "X                 X",
        "XXXXXXXXXXXXXXXXXXX"
    };

    private final HashSet<Block> walls = new HashSet<>();
    private final HashSet<Block> foods = new HashSet<>();
    private final HashSet<Block> ghosts = new HashSet<>();
    private Block pacman;

    private final char[] directions = {'U', 'D', 'L', 'R'};
    private final Random random = new Random();
    private final Timer gameLoop;

    private int score = 0;
    private int lives = 3;
    private int level = 1;
    private boolean gameOver = false;
    private int mouthTick = 0;

    public PacMan(int rowCount, int columnCount, int tileSize, int boardWidth, int boardHeight) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.tileSize = tileSize;
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;

        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        loadMap();
        initGhosts();

        gameLoop = new Timer(50, this); // 20 FPS -> 160 px/sec
        gameLoop.start();
    }

    private void loadMap() {
        walls.clear();
        foods.clear();
        ghosts.clear();

        for (int r = 0; r < rowCount; r++) {
            String row = tileMap[r];
            for (int c = 0; c < columnCount; c++) {
                char tileChar = row.charAt(c);
                int x = c * tileSize;
                int y = r * tileSize;

                switch (tileChar) {
                    case 'X' -> walls.add(new Block(x, y, tileSize, tileSize, new Color(33, 85, 205)));
                    case 'b' -> ghosts.add(new Block(x, y, tileSize, tileSize, new Color(56, 189, 248)));
                    case 'o' -> ghosts.add(new Block(x, y, tileSize, tileSize, new Color(251, 146, 60)));
                    case 'p' -> ghosts.add(new Block(x, y, tileSize, tileSize, new Color(244, 114, 182)));
                    case 'r' -> ghosts.add(new Block(x, y, tileSize, tileSize, new Color(239, 68, 68)));
                    case 'P' -> pacman = new Block(x, y, tileSize, tileSize, Color.YELLOW);
                    case ' ' -> foods.add(new Block(x + 14, y + 14, 4, 4, new Color(255, 224, 178)));
                    default -> {
                        // 'O' empty tunnel/ghost-house spacing
                    }
                }
            }
        }
    }

    private void initGhosts() {
        for (Block ghost : ghosts) {
            char dir = directions[random.nextInt(directions.length)];
            ghost.updateDirection(dir);
        }
    }

    private void resetPositions() {
        pacman.reset();
        for (Block ghost : ghosts) {
            ghost.reset();
            ghost.updateDirection(directions[random.nextInt(directions.length)]);
        }
    }

    private boolean collision(Block a, Block b) {
        return a.x < b.x + b.width
                && a.x + a.width > b.x
                && a.y < b.y + b.height
                && a.y + a.height > b.y;
    }

    private void wrapHorizontalTunnel(Block entity) {
        if (entity.x + entity.width <= 0) {
            entity.x = boardWidth - tileSize;
        } else if (entity.x >= boardWidth) {
            entity.x = 0;
        }
    }

    private void move() {
        mouthTick++;

        // Move Pac-Man and rollback on wall hit
        pacman.x += pacman.velocityX;
        pacman.y += pacman.velocityY;
        wrapHorizontalTunnel(pacman);

        for (Block wall : walls) {
            if (collision(pacman, wall)) {
                pacman.x -= pacman.velocityX;
                pacman.y -= pacman.velocityY;
                break;
            }
        }

        // Move Ghosts and check Pac-Man collision
        for (Block ghost : ghosts) {
            if (collision(ghost, pacman)) {
                lives--;
                if (lives <= 0) {
                    gameOver = true;
                    return;
                }
                resetPositions();
                return;
            }

            // Force ghosts out of center tunnel corridor on row 9
            if (ghost.y == tileSize * 9 && ghost.direction != 'U' && ghost.direction != 'D') {
                if (random.nextInt(4) == 0) {
                    ghost.updateDirection('U');
                }
            }

            ghost.x += ghost.velocityX;
            ghost.y += ghost.velocityY;
            wrapHorizontalTunnel(ghost);

            boolean hitWall = false;
            for (Block wall : walls) {
                if (collision(ghost, wall)) {
                    hitWall = true;
                    break;
                }
            }

            if (hitWall) {
                ghost.x -= ghost.velocityX;
                ghost.y -= ghost.velocityY;
                ghost.updateDirection(directions[random.nextInt(directions.length)]);
            } else if (ghost.x % tileSize == 0 && ghost.y % tileSize == 0 && random.nextInt(5) == 0) {
                // Occasional random turn at aligned grid intersections
                ghost.updateDirection(directions[random.nextInt(directions.length)]);
            }
        }

        // Eat pellets
        Block eatenFood = null;
        for (Block food : foods) {
            if (collision(pacman, food)) {
                eatenFood = food;
                score += 10;
                break;
            }
        }
        if (eatenFood != null) {
            foods.remove(eatenFood);
        }

        // Level clear!
        if (foods.isEmpty()) {
            level++;
            score += 200;
            loadMap();
            resetPositions();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw((Graphics2D) g);
    }

    private void draw(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw maze walls
        for (Block wall : walls) {
            g2.setColor(wall.color);
            g2.fillRoundRect(wall.x + 1, wall.y + 1, wall.width - 2, wall.height - 2, 6, 6);
        }

        // Draw food pellets
        for (Block food : foods) {
            g2.setColor(food.color);
            g2.fillOval(food.x, food.y, food.width, food.height);
        }

        // Draw Pac-Man with animated mouth opening in active direction
        drawPacMan(g2);

        // Draw Ghosts
        for (Block ghost : ghosts) {
            drawGhost(g2, ghost);
        }

        // Draw HUD
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.setColor(Color.WHITE);
        if (gameOver) {
            g2.setColor(new Color(248, 113, 113));
            g2.drawString("GAME OVER! Score: " + score + "  |  Press any key to restart", 16, 23);
        } else {
            g2.drawString("Lives: " + lives + "   Score: " + score + "   Level: " + level, 16, 23);
        }
    }

    private void drawPacMan(Graphics2D g2) {
        g2.setColor(pacman.color);
        int mouthAngle = (mouthTick % 6 < 3) ? 45 : 12;
        int baseAngle = switch (pacman.direction) {
            case 'R' -> 0;
            case 'U' -> 90;
            case 'L' -> 180;
            case 'D' -> 270;
            default -> 0;
        };
        g2.fillArc(pacman.x + 2, pacman.y + 2, pacman.width - 4, pacman.height - 4,
                baseAngle + mouthAngle, 360 - (2 * mouthAngle));
    }

    private void drawGhost(Graphics2D g2, Block ghost) {
        g2.setColor(ghost.color);
        int gx = ghost.x + 2;
        int gy = ghost.y + 2;
        int size = tileSize - 4;
        g2.fillArc(gx, gy, size, size, 0, 180);
        g2.fillRect(gx, gy + size / 2, size, size / 2 - 2);

        // Eyes
        g2.setColor(Color.WHITE);
        g2.fillOval(gx + 5, gy + 7, 7, 9);
        g2.fillOval(gx + 16, gy + 7, 7, 9);
        g2.setColor(Color.BLUE);
        int eyeDx = (ghost.direction == 'R') ? 2 : (ghost.direction == 'L' ? 0 : 1);
        g2.fillOval(gx + 6 + eyeDx, gy + 10, 4, 4);
        g2.fillOval(gx + 17 + eyeDx, gy + 10, 4, 4);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            move();
        } else {
            gameLoop.stop();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver) {
            score = 0;
            lives = 3;
            level = 1;
            gameOver = false;
            loadMap();
            resetPositions();
            gameLoop.start();
            repaint();
            return;
        }

        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP, KeyEvent.VK_W -> pacman.updateDirection('U');
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> pacman.updateDirection('D');
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> pacman.updateDirection('L');
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> pacman.updateDirection('R');
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
