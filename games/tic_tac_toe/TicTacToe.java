import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Day 26 Game: 2-Player Tic-Tac-Toe using a 3x3 2D JButton Array
 */
public class TicTacToe {
    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 680;

    private final JFrame frame = new JFrame("Tic-Tac-Toe");
    private final JLabel textLabel = new JLabel();
    private final JPanel textPanel = new JPanel();
    private final JPanel boardPanel = new JPanel();
    private final JButton restartButton = new JButton("New Round");

    private final JButton[][] board = new JButton[3][3];
    private final String playerX = "X";
    private final String playerO = "O";
    private String currentPlayer = playerX;

    private boolean gameOver = false;
    private int turns = 0;
    private int xWins = 0;
    private int oWins = 0;

    public TicTacToe() {
        frame.setSize(BOARD_WIDTH, BOARD_HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textLabel.setBackground(Color.DARK_GRAY);
        textLabel.setForeground(Color.WHITE);
        textLabel.setFont(new Font("Arial", Font.BOLD, 34));
        textLabel.setHorizontalAlignment(SwingConstants.CENTER);
        textLabel.setText(currentPlayer + "'s turn  |  X: 0  O: 0");
        textLabel.setOpaque(true);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel);
        frame.add(textPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.DARK_GRAY);
        frame.add(boardPanel, BorderLayout.CENTER);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton tile = new JButton();
                board[r][c] = tile;
                boardPanel.add(tile);

                tile.setBackground(Color.DARK_GRAY);
                tile.setForeground(Color.WHITE);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);

                tile.addActionListener(e -> {
                    if (gameOver) {
                        return;
                    }
                    JButton clicked = (JButton) e.getSource();
                    if (clicked.getText().isEmpty()) {
                        clicked.setText(currentPlayer);
                        clicked.setForeground(currentPlayer.equals(playerX)
                                ? new Color(56, 189, 248)
                                : new Color(248, 113, 113));
                        turns++;
                        checkWinner();
                        if (!gameOver) {
                            currentPlayer = currentPlayer.equals(playerX) ? playerO : playerX;
                            textLabel.setText(currentPlayer + "'s turn  |  X: " + xWins + "  O: " + oWins);
                        }
                    }
                });
            }
        }

        restartButton.setFont(new Font("Arial", Font.BOLD, 20));
        restartButton.setFocusable(false);
        restartButton.addActionListener(e -> resetBoard());
        frame.add(restartButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void checkWinner() {
        // Horizontal rows
        for (int r = 0; r < 3; r++) {
            if (isMatch(board[r][0], board[r][1], board[r][2])) {
                highlightWinner(board[r][0], board[r][1], board[r][2]);
                return;
            }
        }

        // Vertical columns
        for (int c = 0; c < 3; c++) {
            if (isMatch(board[0][c], board[1][c], board[2][c])) {
                highlightWinner(board[0][c], board[1][c], board[2][c]);
                return;
            }
        }

        // Main diagonal
        if (isMatch(board[0][0], board[1][1], board[2][2])) {
            highlightWinner(board[0][0], board[1][1], board[2][2]);
            return;
        }

        // Anti-diagonal
        if (isMatch(board[0][2], board[1][1], board[2][0])) {
            highlightWinner(board[0][2], board[1][1], board[2][0]);
            return;
        }

        // Tie check (all 9 squares filled without a winner)
        if (turns == 9) {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    setTieStyle(board[r][c]);
                }
            }
            textLabel.setText("Tie!  |  X: " + xWins + "  O: " + oWins);
            gameOver = true;
        }
    }

    private boolean isMatch(JButton a, JButton b, JButton c) {
        return !a.getText().isEmpty()
                && a.getText().equals(b.getText())
                && b.getText().equals(c.getText());
    }

    private void highlightWinner(JButton a, JButton b, JButton c) {
        JButton[] winners = {a, b, c};
        for (JButton tile : winners) {
            tile.setForeground(new Color(74, 222, 128));
            tile.setBackground(new Color(30, 41, 59));
        }
        if (currentPlayer.equals(playerX)) {
            xWins++;
        } else {
            oWins++;
        }
        textLabel.setText(currentPlayer + " wins!  |  X: " + xWins + "  O: " + oWins);
        gameOver = true;
    }

    private void setTieStyle(JButton tile) {
        tile.setForeground(Color.ORANGE);
        tile.setBackground(new Color(55, 65, 81));
    }

    private void resetBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c].setText("");
                board[r][c].setBackground(Color.DARK_GRAY);
                board[r][c].setForeground(Color.WHITE);
            }
        }
        currentPlayer = playerX;
        turns = 0;
        gameOver = false;
        textLabel.setText(currentPlayer + "'s turn  |  X: " + xWins + "  O: " + oWins);
    }
}
