import java.util.*;

class Solution{
    public static boolean isduplicate(String str){
        Stack<Character>s = new Stack<>();
        for (int i =0;i<str.length();i++) {
            char ch = str.charAt(i);
            if(ch == ')'){
                int count = 0;
                while(s.peek() != '('){
                    s.pop();
                    count++;
                }
                if(count == 0){
                    return true; //duplicate
                }else{
                    s.pop(); //pop opening pair
                }
            }else{
                s.push(ch);
            }
        }
        return false; //no duplicates
    }
    public static void main(String[] args){
        String str = "(((a+b)+(a+b)))";
        System.out.println(isduplicate(str));
    }
}