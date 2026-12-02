class solution{
    public static void direction(String str){
        int m = str.length();
        int y=0;
        int x=0;
        for (int i = 0 ; i<m ; i++){
            char dir = str.charAt(i);
            if (dir=='W'){
                x-=1;

            }else if (dir=='N'){
                y+=1;

            }else if (dir=='E'){
                x+=1;
            }
            else if (dir=='S'){
                y-=1;
            }
        }
        System.out.println( "x2 is "+ x + " and y2 is " + y );

        double total = Math.sqrt((x*x)+(y*y));

        System.out.println("sjortest Path is : "+ total);


    }
    public static void main(){
        String str = "WNEENESENNN";
        direction(str);
    }
}