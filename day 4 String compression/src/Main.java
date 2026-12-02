class solution{
    public static void compression(String str){
        int count=1;


        for (int i = 0; i<str.length()-1;i++){

            if (str.charAt(i+1) == str.charAt(i)) {
                count++;
            }else{
                System.out.print(str.charAt(i)+""+count);
                count = 1;
            }



        }
        System.out.println(str.charAt(str.length()-1)+ ""+ count);
    }
    public static void main(String[] args){
        String str = "aaabbbccdddddkkkkkkkkkkkkkkkkkkd";
        compression(str);
    }
}