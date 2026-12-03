import java.io.File;
import java.util.Scanner;

public class MazeData {
    public int rows;
    public int cols;
    public int startRow;
    public int startCol;
    public int endRow;
    public int endCol;
    public int[][] grid;

    // Retrieving maze dimensions, start/end points, and 2D grid from a maze txt file
    public static MazeData loadFromFile(File file) throws Exception {
        MazeData data = new MazeData();
        Scanner scan = new Scanner(file);

        data.rows = scan.nextInt();
        data.cols = scan.nextInt();
        data.startRow = scan.nextInt();
        data.startCol = scan.nextInt();
        data.endRow = scan.nextInt();
        data.endCol = scan.nextInt();

        data.grid = new int[data.rows][data.cols];
        for (int r = 0; r < data.rows; r++) {
            for (int c = 0; c < data.cols; c++) {
                data.grid[r][c] = scan.nextInt();
            }
        }
        scan.close();
        return data;
    }

    // Helper method to check if a coordinate is inside the maze and walkable (1)
    public boolean isWalkable(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols && grid[r][c] == 1;
    }
}
