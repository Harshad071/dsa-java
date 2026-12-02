class Solution{
    public static void StrDup(String str,int idx, StringBuilder newStr,boolean newarr[]){
        if(idx == str.length()){
            System.out.print(newStr.toString());
            return;
        }
        char currChar = str.charAt(idx);

        if(newarr[currChar - 'a']==true){
            StrDup(str,idx+1, newStr, newarr);
        }
        else{
            newarr[currChar - 'a']=true;
            StrDup(str,idx+1,newStr.append(currChar), newarr);
        }

    }
    public static void main(String args[]){
        String str = "hhaarrsshhaadd";

        StrDup(str,0, new StringBuilder(""),new boolean[26]);
    }
}
