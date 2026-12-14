import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * Day 21: First Java Swing Window (JFrame, JPanel, JLabel, JButton, Layout Managers)
 *
 * Compile: javac FirstWindow.java
 * Run:     java FirstWindow
 */
public class FirstWindow {
    public static void main(String[] args) {
        // Always launch Swing GUIs on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(FirstWindow::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("30 Days Of Java - Day 21");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());

        // Top header label
        JLabel statusLabel = new JLabel("Click the button to power up!", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 22));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setBackground(new Color(30, 41, 59));
        statusLabel.setOpaque(true);
        statusLabel.setPreferredSize(new Dimension(500, 60));
        frame.add(statusLabel, BorderLayout.NORTH);

        // Center game-style canvas panel
        JPanel centerPanel = new JPanel();
        centerPanel.setPreferredSize(new Dimension(500, 300));
        centerPanel.setBackground(new Color(15, 23, 42));
        frame.add(centerPanel, BorderLayout.CENTER);

        // Bottom interactive button
        JButton actionButton = new JButton("Collect Coin (+1)");
        actionButton.setFont(new Font("Arial", Font.BOLD, 16));
        actionButton.setFocusable(false);

        final int[] coins = {0};
        actionButton.addActionListener(e -> {
            coins[0]++;
            statusLabel.setText("Coins Collected: " + coins[0]);
        });
        frame.add(actionButton, BorderLayout.SOUTH);

        frame.pack();                    // Sizes frame tightly around panel preferred sizes
        frame.setLocationRelativeTo(null); // Centers window on screen
        frame.setVisible(true);
    }
}
