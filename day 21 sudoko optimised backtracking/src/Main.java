// Valid Sudoku: O(81) time, O(1) space | Sudoku Solver: O(9^81) worst time, O(81) space

class SudokuProgram {

    static boolean[][] row = new boolean[9][10];
    static boolean[][] col = new boolean[9][10];
    static boolean[][] box = new boolean[9][10];

    public static void main(String[] args) {

        char[][] board = {
                {'.','.','9','7','4','8','.','.','.'},
                {'7','.','.','.','.','.','.','.','.'},
                {'.','2','.','1','.','9','.','.','.'},
                {'.','.','7','.','.','.','2','4','.'},
                {'.','6','4','.','1','.','5','9','.'},
                {'.','9','8','.','.','.','3','.','.'},
                {'.','.','.','8','.','3','.','2','.'},
                {'.','.','.','.','.','.','.','.','6'},
                {'.','.','.','2','7','5','9','.','.'}
        };

        System.out.println("Is board valid? " + isValidSudoku(board));

        solveSudoku(board);

        System.out.println("\nSolved Sudoku:");
        print(board);
    }

    // ---------------- VALID SUDOKU ----------------

    public static boolean isValidSudoku(char[][] board){

        boolean[][] row = new boolean[9][10];
        boolean[][] col = new boolean[9][10];
        boolean[][] box = new boolean[9][10];

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){

                if(board[i][j]=='.') continue;

                int num = board[i][j]-'0';
                int b = (i/3)*3 + j/3;

                if(row[i][num] || col[j][num] || box[b][num])
                    return false;

                row[i][num] = true;
                col[j][num] = true;
                box[b][num] = true;
            }
        }

        return true;
    }

    // ---------------- SOLVE SUDOKU ----------------

    public static void solveSudoku(char[][] board){

        initialise(board);
        solve(board,0,0);
    }

    public static void initialise(char[][] board){

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){

                if(board[i][j] != '.'){

                    int num = board[i][j] - '0';
                    int b = (i/3)*3 + j/3;

                    row[i][num] = true;
                    col[j][num] = true;
                    box[b][num] = true;
                }
            }
        }
    }

    public static boolean solve(char[][] board,int r,int c){

        if(r==9) return true;

        int nextRow = r;
        int nextCol = c+1;

        if(nextCol==9){
            nextRow++;
            nextCol=0;
        }

        if(board[r][c] != '.')
            return solve(board,nextRow,nextCol);

        int b = (r/3)*3 + c/3;

        for(char digit='1';digit<='9';digit++){

            int d = digit - '0';

            if(row[r][d] || col[c][d] || box[b][d])
                continue;

            board[r][c] = digit;

            row[r][d] = true;
            col[c][d] = true;
            box[b][d] = true;

            if(solve(board,nextRow,nextCol))
                return true;

            board[r][c] = '.';

            row[r][d] = false;
            col[c][d] = false;
            box[b][d] = false;
        }

        return false;
    }

    // ---------------- PRINT BOARD ----------------

    public static void print(char[][] board){

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}