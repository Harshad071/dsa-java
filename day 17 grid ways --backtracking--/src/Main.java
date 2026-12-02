class soluion{
    public static void main(){
        int n=7,m=1;
        int grid = gridway(n,m,0,0);
        System.out.println("total ways are "+grid);
        long total = uniquePaths(n,m);
        System.out.println("Total ways using formula is : "+total);

    }
    //brute (O(2^n+m))
    public static int gridway(int n,int m, int i, int j){
        if(i == n-1 && j == m-1){
            return 1;
        }else if(i>=n || j>=m){
            return 0;
        }
        int way1 = gridway(n,m,i+1,j);
        int way2 = gridway(n,m,i,j+1);

        return way1+way2;

    }
    //optmised (O(n+m))
    public static long factorial(int x) {
        long fact = 1;
        for (int i = 2; i <= x; i++) {
            fact *= i;
        }
        return fact;
    }

    public static long uniquePaths(int n, int m) {
        long numerator = factorial(n + m - 2);
        long denominator = factorial(n - 1) * factorial(m - 1);
        return numerator / denominator;
    }


}
