class Solution{
    static void english(int number){
        String digits[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
        //base case
        if(number ==0 ){
            return;
        }
        //kaam
        int last = number % 10;

        english(number/10);
        System.out.print(digits[last]+" ");

    }
    public static void main(){
        int number = 1987;
        english(number);
    }
}