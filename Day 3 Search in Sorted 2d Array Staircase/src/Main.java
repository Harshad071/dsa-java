class solution{
    public static void StaircaseSearch(int matrix[][], int key){
        int col = 0;
        int row = matrix.length-1;

        while(col <= matrix[0].length-1 && row >= 0){
            if (key == matrix[row][col]){
                System.out.println("key found at ("+ row + ","+ col +")");
                return;

            } else if (key > matrix[row][col]) {
                col++;
            }else{
                row--;
            }
        }
        System.out.println("Key not found");

    }
    public static void main(){

        int array [][] = {{10,20,30,40},
                {15, 25, 35, 45},
                {16,26,36,46},
                {17, 27, 37, 47}};
        StaircaseSearch(array , 25);
    }
}