class Solution{
    public static void main(String[] args){
        int n=5;
        System.out.println(fact(n));
    }
    public static int fact(int n){
        if (n==0){
            return 1;
        }
        int fn = n* fact(n-1);
        System.out.println(fn);
        return fn;

    }
}