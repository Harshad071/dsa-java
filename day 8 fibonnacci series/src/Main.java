class solution{
    public static void main(){
        int n=30;
//        fib(n);
        System.out.println(fib(n));

    }

    public static int fib(int n){
        if (n ==0 || n==1){
            return 1;

        }
        int fm1=fib(n-1);
        int fm2=fib(n-2);

        int fb = fm1+fm2;



        return fb;


    }


}
