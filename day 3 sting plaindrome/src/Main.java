class solution{
    public static void Palindrome(String str){
        int n = str.length();
        for (int i = 0 ; i<n/2 ; i++){
            if (str.charAt(i)!=str.charAt(n-1-i)){
                System.out.println("String "+ str + " is not Palindrome ");
                return;
            }


        }
        System.out.println("String "+ str + " is a plaindrome ");


    }
    public static void main(){
        String str = "nooon";
        Palindrome(str);
    }
}
