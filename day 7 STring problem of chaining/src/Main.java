import java.awt.datatransfer.StringSelection;

class Solution{
    public static void main(String[] args){
        String s = "abcde";
        String[] words = {"ab","bc","cd","adef","acd"};

        StringSeq(s, words);


    }
    public static void StringSeq(String str, String[] words){
        int count = 0 ;
        for (int i =0 ; i< words.length; i++){
            if (str.contains(words[i])){
                count++;
            }

        }
        System.out.println(count);


    }
}
