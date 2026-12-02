class solution{
    public static void subset(String str, String ans , int i ){
        if(i==str.length()){
            System.out.println(ans);
            return;
        }
        //yes
        subset(str,ans+str.charAt(i),i+1);
        //no
        subset(str,ans,i+1);
    }
    public static void main(){
        String str="abc";
        subset(str, " ",0);

    }
}