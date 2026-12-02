class Solution{
    public static void evenodd(int num){
        if ((num & 1)==0){
            System.out.print("number is even");
        }else{
            System.out.print("Number is odd");
        }
    }
    public static void main(){
        int num = 11;
        evenodd(num);

    }
}