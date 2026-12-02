import java.util.*;

class solution{
    public static void palindrome(String str){
        for(int i =0; i<str.length()/2;i++){
            if(str.charAt(i) != str.charAt(str.length()-i-1)){
                System.out.println("String "+ str +" is not a palindrome");
            }
        }
    }
    public static void main(){
        String str = "nooon";
        palindrome(str);
    }
}