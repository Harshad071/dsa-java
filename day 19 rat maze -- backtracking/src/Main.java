class Solution {
    public static void main(String[] args) {
        int maze[][] = {
                {1,1,0,0},
                {1,0,0,0},
                {1,0,0,0},
                {1,1,1,1}
        };
        int n = maze.length;
        boolean[][] visited = new boolean[n][n];

        boolean result = grid(maze, visited, n-1, n-1, 0, 0);

        System.out.println("Path exists? " + result);
        System.out.println("Path taken (1 = path, 0 = not taken):");
        printPath(visited);
    }

    // backtracking to find path
    public static boolean grid(int[][] maze, boolean[][] visited,
                               int row, int col, int i, int j) {
        // out of bounds
        if(i < 0 || j < 0 || i > row || j > col)
            return false;

        // blocked or already visited
        if(maze[i][j] == 0 || visited[i][j])
            return false;

        // destination reached
        if(i == row && j == col) {
            visited[i][j] = true; // mark destination
            return true;
        }

        // mark current cell
        visited[i][j] = true;

        // explore 4 directions
        if(grid(maze, visited, row, col, i+1, j)) return true; // down
        if(grid(maze, visited, row, col, i, j+1)) return true; // right
        if(grid(maze, visited, row, col, i-1, j)) return true; // up
        if(grid(maze, visited, row, col, i, j-1)) return true; // left

        // backtrack
        visited[i][j] = false;
        return false;
    }

    // print visited path
    public static void printPath(boolean[][] visited) {
        for(int i = 0; i < visited.length; i++) {
            for(int j = 0; j < visited[0].length; j++) {
                System.out.print(visited[i][j] ? "1 " : "0 ");
            }
            System.out.println();
        }
    }
}
