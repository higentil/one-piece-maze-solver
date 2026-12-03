import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.*;
import java.util.List;

public class MazeGUI {

    private MazeData maze;
    private int playerRow, playerCol;
    private JButton[][] tiles;
    private JPanel gridPanel;
    private JFrame window;
    private List<String> playerSteps = new ArrayList<>();
    private javax.swing.Timer walkTimer;

    private final Icon luffyIcon = new LuffyIcon();
    private final Icon treasureIcon = new TreasureIcon();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MazeGUI().start());
    }

    public void start() {
        window = new JFrame("One Piece Maze Solver - Help Luffy find path to the Treasure!");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout());

        gridPanel = new JPanel();
        window.add(gridPanel, BorderLayout.CENTER);

        // Bottom Controls
        JPanel buttonBar = new JPanel();
        JButton loadBtn = new JButton("Load Maze File");
        JButton resetBtn = new JButton("Reset");
        JButton solveBtn = new JButton("Auto-Solve");

        loadBtn.setFocusable(false);
        resetBtn.setFocusable(false);
        solveBtn.setFocusable(false);

        buttonBar.add(loadBtn);
        buttonBar.add(resetBtn);
        buttonBar.add(solveBtn);
        window.add(buttonBar, BorderLayout.SOUTH);

        loadBtn.addActionListener(e -> chooseFile());
        resetBtn.addActionListener(e -> resetBoard());
        solveBtn.addActionListener(e -> runAutoSolve());

        // Arrow Keys for Manual Play mode
        window.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (walkTimer != null && walkTimer.isRunning()) return;
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP -> movePlayer(-1, 0);
                    case KeyEvent.VK_DOWN -> movePlayer(1, 0);
                    case KeyEvent.VK_LEFT -> movePlayer(0, -1);
                    case KeyEvent.VK_RIGHT -> movePlayer(0, 1);
                }
            }
        });

        File defaultMaze = new File("maze.txt");
        if (defaultMaze.exists()) {
            loadMazeFile(defaultMaze);
        }

        window.setSize(580, 640);
        window.setLocationRelativeTo(null);
        window.setFocusable(true);
        window.setVisible(true);
    }

    private void chooseFile() {
        if (walkTimer != null) walkTimer.stop();
        JFileChooser chooser = new JFileChooser(".");
        if (chooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
            loadMazeFile(chooser.getSelectedFile());
        }
    }

    private void loadMazeFile(File file) {
        try {
            maze = MazeData.loadFromFile(file);
            resetBoard();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(window, "Error loading maze file!");
        }
    }

    private void resetBoard() {
        if (walkTimer != null) walkTimer.stop();
        if (maze == null) return;

        playerRow = maze.startRow;
        playerCol = maze.startCol;
        playerSteps.clear();
        playerSteps.add(formatCoord(playerRow, playerCol));

        gridPanel.removeAll();
        gridPanel.setLayout(new GridLayout(maze.rows, maze.cols));
        tiles = new JButton[maze.rows][maze.cols];

        for (int r = 0; r < maze.rows; r++) {
            for (int c = 0; c < maze.cols; c++) {
                JButton tile = new JButton();
                tile.setEnabled(false);
                tile.setMargin(new Insets(0, 0, 0, 0));
                tile.setBackground(maze.grid[r][c] == 0 ? new Color(50, 55, 65) : Color.WHITE);
                tiles[r][c] = tile;
                gridPanel.add(tile);
            }
        }

        tiles[maze.startRow][maze.startCol].setBackground(new Color(255, 218, 185));
        setTileIcon(maze.startRow, maze.startCol, luffyIcon);

        tiles[maze.endRow][maze.endCol].setBackground(new Color(144, 238, 144));
        setTileIcon(maze.endRow, maze.endCol, treasureIcon);

        gridPanel.revalidate();
        gridPanel.repaint();
        window.requestFocusInWindow();
    }

    private void movePlayer(int dRow, int dCol) {
        if (maze == null) return;

        int nextR = playerRow + dRow;
        int nextC = playerCol + dCol;

        if (maze.isWalkable(nextR, nextC)) {
            setTileIcon(playerRow, playerCol, null);
            if (playerRow == maze.startRow && playerCol == maze.startCol) {
                tiles[playerRow][playerCol].setBackground(new Color(255, 218, 185));
                tiles[playerRow][playerCol].setText("S");
            } else {
                tiles[playerRow][playerCol].setBackground(new Color(255, 243, 176));
                tiles[playerRow][playerCol].setText("");
            }

            playerRow = nextR;
            playerCol = nextC;
            playerSteps.add(formatCoord(playerRow, playerCol));

            tiles[playerRow][playerCol].setText("");
            setTileIcon(playerRow, playerCol, luffyIcon);

            if (playerRow == maze.endRow && playerCol == maze.endCol) {
                tiles[playerRow][playerCol].setBackground(Color.GREEN);
                System.out.println("Luffy's Manual Route: " + playerSteps);
                JOptionPane.showMessageDialog(window,
                        "Luffy found the treasure in " + playerSteps.size() + " steps!\n" + playerSteps);
            }
        }
    }

    private void runAutoSolve() {
        if (maze == null) return;
        resetBoard();

        MazeSolver.SolveResult result = MazeSolver.solve(maze);

        // Dead-end cells light gray colored
        for (int r = 0; r < maze.rows; r++) {
            for (int c = 0; c < maze.cols; c++) {
                if (result.visited[r][c] && !(r == maze.startRow && c == maze.startCol)
                        && !(r == maze.endRow && c == maze.endCol)) {
                    tiles[r][c].setBackground(Color.LIGHT_GRAY);
                }
            }
        }

        if (result.found) {
            List<String> routeText = new ArrayList<>();
            for (int[] pt : result.winPath) {
                routeText.add(formatCoord(pt[0], pt[1]));
            }
            System.out.println("Stack Route: " + routeText);
            animeLuffyWalk(result.winPath, routeText);
        } else {
            JOptionPane.showMessageDialog(window, "No path to the Treasure found!");
        }
    }

    private void animeLuffyWalk(List<int[]> pathCoords, List<String> routeText) {
        final int[] stepIndex = {0};

        walkTimer = new javax.swing.Timer(140, e -> {
            if (stepIndex[0] > 0) {
                int[] prev = pathCoords.get(stepIndex[0] - 1);
                setTileIcon(prev[0], prev[1], null);
                if (prev[0] == maze.startRow && prev[1] == maze.startCol) {
                    tiles[prev[0]][prev[1]].setText("S");
                } else {
                    tiles[prev[0]][prev[1]].setBackground(Color.CYAN);
                }
            }

            int[] curr = pathCoords.get(stepIndex[0]);
            setTileIcon(curr[0], curr[1], luffyIcon);
            playerRow = curr[0];
            playerCol = curr[1];
            stepIndex[0]++;

            if (stepIndex[0] >= pathCoords.size()) {
                walkTimer.stop();
                tiles[maze.endRow][maze.endCol].setBackground(Color.GREEN);
                JOptionPane.showMessageDialog(window,
                        "Luffy reached the Treasure in " + routeText.size() + " steps!\n" + routeText);
            }
        });

        walkTimer.start();
    }

    private void setTileIcon(int r, int c, Icon icon) {
        tiles[r][c].setIcon(icon);
        tiles[r][c].setDisabledIcon(icon);
    }

    private String formatCoord(int r, int c) {
        return "(" + r + "," + c + ")";
    }
}
