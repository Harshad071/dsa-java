class soultion {

    public static int DiagonalSum(int matrix[][]){
        int sum = 0;
        for (int i = 0 ; i < matrix.length ; i++){
            //pd = i==j
            sum += matrix[i][i];

            //secondary diagonal = i+j = n-1 ; j=n-i-1 ; n=matrix.length;
            if ( i != matrix.length-i-1) { //to not add middle element twice , once added in primary diagonal , eg(1,1),(2,2)
                sum += matrix[i][matrix.length - i - 1];
            }


        }
        System.out.println(sum);
        return sum;
    }
    public static void main(){
        int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};

        DiagonalSum(matrix);

    }
}