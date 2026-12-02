import java.util.*;

class Solution{
    public static void anagram(String str1, String str2){
        if (str1.length()==str2.length()){
            char[] strA1=str1.toCharArray();
            char[] strA2=str2.toCharArray();

            Arrays.sort(strA1);
            Arrays.sort(strA2);

            if (Arrays.equals(strA1,strA2)){
                System.out.print("Words "+ str1 + " and "+ str2 + " are anagrams ");
            }else{
                System.out.print("Words "+ str1 + " and "+ str2 + " are not anagrams ");
            }

        }else{
            System.out.print("Words "+ str1 + " and "+ str2 + " are not anagrams ");
        }
    }
    public static void main(){
        String str1= "rcae";
        String str2 = "care";

        anagram(str1,str2);
    }

}