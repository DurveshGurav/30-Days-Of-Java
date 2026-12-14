import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Day 28 Game: Sudoku (9x9 Grid with 3x3 Sub-Box Borders & Number Palette)
 */
public class Sudoku {

    private static class Tile extends JButton {
        final int r;
        final int c;

        Tile(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 680;

    private final String[] puzzle = {
        "--74916-5",
        "2---6-3-9",
        "-----7-1-",
        "-586----4",
        "--3----9-",
        "--62--187",
        "9-4-7---2",
        "67-83----",
        "81--45---"
    };

    private final String[] solution = {
        "387491625",
        "241568379",
        "569327418",
        "758619234",
        "123784596",
        "496253187",
        "934176852",
        "675832941",
        "812945763"
    };

    private final JFrame frame = new JFrame("Sudoku");
    private final JLabel textLabel = new JLabel();
    private final JPanel textPanel = new JPanel();
    private final JPanel boardPanel = new JPanel();
    private final JPanel buttonsPanel = new JPanel();
    private final Tile[][] boardTiles = new Tile[9][9];

    private JButton numSelected = null;
    private int errors = 0;
    private int remainingBlanks = 0;

    public Sudoku() {
        frame.setSize(BOARD_WIDTH, BOARD_HEIGHT);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        textLabel.setFont(new Font("Arial", Font.BOLD, 28));
        textLabel.setHorizontalAlignment(SwingConstants.CENTER);
        textLabel.setOpaque(true);
        textLabel.setBackground(new Color(30, 41, 59));
        textLabel.setForeground(Color.WHITE);

        textPanel.setLayout(new BorderLayout());
        textPanel.add(textLabel, BorderLayout.CENTER);
        frame.add(textPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(9, 9));
        setupTiles();
        frame.add(boardPanel, BorderLayout.CENTER);

        buttonsPanel.setLayout(new GridLayout(1, 10));
        setupButtons();
        frame.add(buttonsPanel, BorderLayout.SOUTH);

        updateStatus();
        frame.setVisible(true);
    }

    private void setupTiles() {
        boardPanel.removeAll();
        remainingBlanks = 0;

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                Tile tile = new Tile(r, c);
                boardTiles[r][c] = tile;

                char tileChar = puzzle[r].charAt(c);
                if (tileChar != '-') {
                    tile.setFont(new Font("Arial", Font.BOLD, 22));
                    tile.setText(String.valueOf(tileChar));
                    tile.setBackground(new Color(226, 232, 240));
                    tile.setForeground(Color.BLACK);
                } else {
                    tile.setFont(new Font("Arial", Font.PLAIN, 22));
                    tile.setBackground(Color.WHITE);
                    tile.setForeground(new Color(37, 99, 235));
                    remainingBlanks++;
                }

                // Thick borders between 3x3 Sudoku sub-boxes
                int top = (r % 3 == 0) ? 3 : 1;
                int left = (c % 3 == 0) ? 3 : 1;
                int bottom = (r == 8) ? 3 : 1;
                int right = (c == 8) ? 3 : 1;
                tile.setBorder(BorderFactory.createMatteBorder(top, left, bottom, right, Color.BLACK));
                tile.setFocusable(false);

                tile.addActionListener(e -> {
                    Tile clicked = (Tile) e.getSource();
                    if (numSelected == null || !clicked.getText().isEmpty()) {
                        return;
                    }

                    String chosenNum = numSelected.getText();
                    String correctNum = String.valueOf(solution[clicked.r].charAt(clicked.c));

                    if (chosenNum.equals(correctNum)) {
                        clicked.setText(chosenNum);
                        clicked.setBackground(new Color(220, 252, 231));
                        remainingBlanks--;
                        updateStatus();
                    } else {
                        errors++;
                        updateStatus();
                    }
                });

                boardPanel.add(tile);
            }
        }
    }

    private void setupButtons() {
        for (int i = 1; i <= 9; i++) {
            JButton button = new JButton(String.valueOf(i));
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setFocusable(false);
            button.setBackground(Color.WHITE);

            button.addActionListener(e -> {
                if (numSelected != null) {
                    numSelected.setBackground(Color.WHITE);
                }
                numSelected = (JButton) e.getSource();
                numSelected.setBackground(new Color(191, 219, 254));
            });
            buttonsPanel.add(button);
        }

        JButton resetButton = new JButton("↺");
        resetButton.setToolTipText("Reset Puzzle");
        resetButton.setFont(new Font("Arial", Font.BOLD, 20));
        resetButton.setFocusable(false);
        resetButton.setBackground(new Color(254, 243, 199));
        resetButton.addActionListener(e -> resetPuzzle());
        buttonsPanel.add(resetButton);
    }

    private void resetPuzzle() {
        errors = 0;
        remainingBlanks = 0;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                Tile tile = boardTiles[r][c];
                char ch = puzzle[r].charAt(c);
                if (ch != '-') {
                    tile.setText(String.valueOf(ch));
                    tile.setBackground(new Color(226, 232, 240));
                } else {
                    tile.setText("");
                    tile.setBackground(Color.WHITE);
                    remainingBlanks++;
                }
            }
        }
        updateStatus();
    }

    private void updateStatus() {
        if (remainingBlanks == 0) {
            textLabel.setText("SOLVED! Total Errors: " + errors);
        } else {
            textLabel.setText("Sudoku  |  Errors: " + errors + "  |  Left: " + remainingBlanks);
        }
    }
}
