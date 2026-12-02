import java.util.*;

class Solution{
    public static void main(String[] args){
        int pairs[][] = {{5,24},{39,60},{5,28},{27,40},{50,90}};

        Arrays.sort(pairs, Comparator.comparingDouble(o->o[1]));

        int chainlen = 1; //always including 1st;
        int pairend = pairs[0][1]; //1st pair end;

        for(int i = 1;i<pairs.length;i++){
            if(pairs[i][0]>pairend){
                chainlen += 1;
                pairend = pairs[i][1];
            }
        }
        System.out.println("Total chain lenght is "+ chainlen);
    }
}