class KnightTour {
    static int N = 5; // size of the board

    public static void main(String[] args) {
        int[][] board = new int[N][N];

        // initialize board with -1 (unvisited)
        for(int i=0;i<N;i++)
            for(int j=0;j<N;j++)
                board[i][j] = -1;

        // starting position
        board[0][0] = 0;

        // possible moves for a knight
        int[] moveX = {2,1,-1,-2,-2,-1,1,2};
        int[] moveY = {1,2,2,1,-1,-2,-2,-1};

        if(knightTour(board, 0, 0, 1, moveX, moveY)) {
            printBoard(board);
        } else {
            System.out.println("No solution exists");
        }
    }

    static boolean knightTour(int[][] board, int x, int y, int movei, int[] moveX, int[] moveY) {
        if(movei == N*N) {
            return true; // all cells visited
        }

        // try all next moves from current coordinate x, y
        for(int k=0;k<8;k++) {
            int nextX = x + moveX[k];
            int nextY = y + moveY[k];

            if(isSafe(nextX, nextY, board)) {
                board[nextX][nextY] = movei; // mark move number
                if(knightTour(board, nextX, nextY, movei+1, moveX, moveY)) {
                    return true;
                } else {
                    board[nextX][nextY] = -1; // backtrack
                }
            }
        }
        return false;
    }

    static boolean isSafe(int x, int y, int[][] board) {
        return (x >= 0 && x < N && y >= 0 && y < N && board[x][y] == -1);
    }

    static void printBoard(int[][] board) {
        for(int i=0;i<N;i++) {
            for(int j=0;j<N;j++) {
                System.out.printf("%2d ", board[i][j]);
            }
            System.out.println();
        }
    }
}
