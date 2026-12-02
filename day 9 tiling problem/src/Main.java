class Solution{
    public static int tiling(int n){
        if(n==0 || n==1){
            return 1;
        }
        int vertical = tiling(n-1); //straight

        int horizontal = tiling(n-2); //sleeping

        int total = vertical + horizontal;
        return total;
    }
    public static void main() {
        System.out.println(tiling(5));
    }
}
