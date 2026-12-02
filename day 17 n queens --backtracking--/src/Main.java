class solution{
    static int count =0;

    public static void printarr(char board[][]){
        //print q value on board

        System.out.println("--------chess borad--------");
        for(int i =0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
    }
    public static boolean issafe(char board[][], int row ,int col){
        //vertical check((row--,col)
        for(int i = row-1 ; i>=0;i--){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        //left diagonal (row-1,col-1)
        for(int i= row-1,j = col-1; i>=0 && j>=0; i--,j--  ){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        //right diagonal(row-1,col+1)
        for(int i=row-1, j = col+1 ; i>=0 && j<board.length;i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }
    public static void queen(char board[][], int row){
        if(board.length == row){
            printarr(board);
            count++;
            return;
        }
        for(int i = 0;i<board.length;i++){
            if (issafe(board,row, i) == true){ //check if queen is safe to place
                board[row][i]='Q';             //place queen
                queen(board, row+1 );     //run function recursively
                board[row][i]='-';             //remove previous Q

            }
        }
    }
    public static void main(){
        int n=4;
        char board [][] = new char [n][n];
        //intitialise board
        for(int i =0;i<board.length;i++){
            for(int j = 0;j<board.length;j++){
                board[i][j]='-';
            }
        }
        queen(board, 0);
        System.out.println("Total ways to solve n queesn is : " + count );
    }
}