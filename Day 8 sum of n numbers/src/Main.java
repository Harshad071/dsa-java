class solution{
    public static void main(){
        int n=5;
        sum(n);

    }
    public static int sum(int n){
        if (n==1){
            return 1;
        }
        int sn = n + sum(n-1);
        System.out.println(sn);
        return sn;
    }

}