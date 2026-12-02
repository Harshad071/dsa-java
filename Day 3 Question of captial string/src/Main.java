class solution{
    public static void Capital(String str){
        StringBuilder st = new StringBuilder("");
        char sh = str.charAt(0);
        sh=Character.toUpperCase(sh);
        st.append(sh);

        for (int i = 1;i<str.length() ; i++){
            char m = str.charAt(i);
            if(str.charAt(i-1)==' ' && i < str.length()-1){
                m=Character.toUpperCase(m);
                st.append(m);

            }else{
                st.append(m);
            }
        }

        System.out.println(st.toString());
    }
    public static void main(){
        String str = "         hello , i am harshad jadhav from pune";
        Capital(str);
    }
}