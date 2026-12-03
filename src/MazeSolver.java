import java.util.*;

public class MazeSolver {

    // Result object containing both visited cells and winning path
    public static class SolveResult {
        public boolean found;
        public boolean[][] visited;
        public List<int[]> winPath = new ArrayList<>();
    }

    // Using Stack to solve the maze
    public static SolveResult solve(MazeData maze) {
        SolveResult result = new SolveResult();
        result.visited = new boolean[maze.rows][maze.cols];

        Stack<int[]> stack = new Stack<>();
        int[][][] parent = new int[maze.rows][maze.cols][2];

        stack.push(new int[]{maze.startRow, maze.startCol});
        result.visited[maze.startRow][maze.startCol] = true;

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; // Up, Down, Left, Right moves

        while (!stack.isEmpty()) {
            int[] current = stack.pop();
            int r = current[0];
            int c = current[1];

            if (r == maze.endRow && c == maze.endCol) {
                result.found = true;
                break;
            }

            for (int[] dir : directions) {
                int nextR = r + dir[0];
                int nextC = c + dir[1];

                if (maze.isWalkable(nextR, nextC) && !result.visited[nextR][nextC]) {
                    result.visited[nextR][nextC] = true;
                    parent[nextR][nextC] = new int[]{r, c};
                    stack.push(new int[]{nextR, nextC});
                }
            }
        }

        // Recreating the winning route from Finish back to Start
        if (result.found) {
            int r = maze.endRow;
            int c = maze.endCol;

            while (!(r == maze.startRow && c == maze.startCol)) {
                result.winPath.add(new int[]{r, c});
                int[] prev = parent[r][c];
                r = prev[0];
                c = prev[1];
            }
            result.winPath.add(new int[]{maze.startRow, maze.startCol});
            Collections.reverse(result.winPath);
        }

        return result;
    }
}
