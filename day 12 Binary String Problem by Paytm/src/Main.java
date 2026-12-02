class Solution{
    static void PrintBinary(int n, int last ,String str){
        //base case
        if(n==0){
            System.out.println(str);
            return;
        }

        //kaam
        PrintBinary(n-1,0,str+"0");

        if(last == 0){
            PrintBinary(n-1,1,str+"1");
        }

    }

    public static void main(){

        PrintBinary(3, 0, "");


    }
}
