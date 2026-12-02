class Solution{
    public static void main(){
        int[][] sudoku = {
                {5,3,0,0,7,0,0,0,0},
                {6,0,0,1,9,5,0,0,0},
                {0,9,8,0,0,0,0,6,0},
                {8,0,0,0,6,0,0,0,3},
                {4,0,0,8,0,3,0,0,1},
                {7,0,0,0,2,0,0,0,6},
                {0,6,0,0,0,0,2,8,0},
                {0,0,0,4,1,9,0,0,5},
                {0,0,0,0,8,0,0,7,9}
        };
        int[][] sudokuno = {
                {5,3,5,0,7,0,0,0,0},
                {6,0,0,1,9,5,0,0,0},
                {0,9,8,0,0,0,0,6,0},
                {8,0,0,0,6,0,0,0,3},
                {4,0,0,8,0,3,0,0,1},
                {7,0,0,0,2,0,0,0,6},
                {0,6,0,0,0,0,2,8,0},
                {0,0,0,4,1,9,0,0,5},
                {0,0,0,0,8,0,0,7,9}
        };

        if(sudoko(sudokuno,0,0)){
            System.out.println("Solution exist");
        }else{
            System.out.println("Solution does not exist");
        }
        print(sudoku);

    }
    public static boolean sudoko(int[][] sudoko , int row , int col){
        if(row==9){
            return true;
        }
        int i= row, j = col+1;
        if(j == 9){
            i += 1;
            j = 0;
        }
        if(sudoko[row][col] != 0){
            return sudoko(sudoko,i,j);
        }
        for (int digit= 1;digit<=9;digit++){
            if(issafe(sudoko,row,col,digit)){
                sudoko[row][col]=digit;
                if(sudoko(sudoko,i,j) == true){
                    return true;
                }
                sudoko[row][col]=0;
            }

        }
        return false;

    }
    public static boolean issafe(int[][] sudoko, int row , int col ,int digit){
        //vertical
        for(int i=0,j=col; i<= 8;i++){
            if(sudoko[i][j]==digit){
                return false;
            }
        }
        //horixontal
        for(int i =row,j=0;j<=8;j++){
            if(sudoko[i][j]==digit){
                return false;
            }
        }
        //grid
        int t = (row/3)*3;
        int k = (col/3)*3;
        for(int i = t; i<t+3 ; i++){
            for(int j=k; j<k+3;j++){
                if(sudoko[i][j] == digit){
                    return false;
                }
            }

        }
        return true;

    }
    public static void print(int sudoko[][]){
        for(int i = 0;i<=8;i++){
            for(int j=0;j<=8;j++){
                System.out.print(sudoko[i][j] + ", ");
            }
            System.out.println();
        }
    }
}