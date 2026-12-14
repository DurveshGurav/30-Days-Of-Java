import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 * Day 23: Swing Timer Game Loop (Update -> Repaint -> Repeat)
 *
 * Compile: javac BouncingBallLoop.java
 * Run:     java BouncingBallLoop
 */
public class BouncingBallLoop extends JPanel implements ActionListener {
    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;

    private int ballX = 100;
    private int ballY = 120;
    private final int ballSize = 36;
    private int velocityX = 4;
    private int velocityY = 3;
    private int bounces = 0;

    private final Timer gameLoop;

    public BouncingBallLoop() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(18, 18, 28));

        // 16ms delay ~ 60 FPS (1000ms / 60 = 16.6ms)
        gameLoop = new Timer(16, this);
        gameLoop.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        update();
        repaint(); // Schedules paintComponent on the EDT
    }

    private void update() {
        ballX += velocityX;
        ballY += velocityY;

        // Bounce off left/right walls
        if (ballX <= 0) {
            ballX = 0;
            velocityX = -velocityX;
            bounces++;
        } else if (ballX + ballSize >= WIDTH) {
            ballX = WIDTH - ballSize;
            velocityX = -velocityX;
            bounces++;
        }

        // Bounce off top/bottom walls
        if (ballY <= 0) {
            ballY = 0;
            velocityY = -velocityY;
            bounces++;
        } else if (ballY + ballSize >= HEIGHT) {
            ballY = HEIGHT - ballSize;
            velocityY = -velocityY;
            bounces++;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw glowing ball
        g2.setColor(new Color(56, 189, 248));
        g2.fillOval(ballX, ballY, ballSize, ballSize);

        // Draw HUD
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("60 FPS Game Loop | Wall Bounces: " + bounces, 16, 28);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Day 23 - Swing Timer Game Loop");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(new BouncingBallLoop());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
