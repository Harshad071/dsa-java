import java.util.ArrayList;
import java.util.*;

class Solution {
    public static void activity(int[] start, int[] end){
        int[][] act = new int [start.length][3];

        for(int i =0 ;i< start.length ; i++){
            act[i][0] = i;
            act[i][1] = start[i];
            act[i][2] = end[i];
        }
        //sorting using lambda function
        Arrays.sort(act,Comparator.comparing(o->o[2]));

        ArrayList<Integer> ans = new ArrayList<>();
        int maximum = 1;
        ans.add(act[0][0]);
        int lastend = act[0][2];

        for(int i=1;i<start.length;i++){
            if(act[i][1] >= lastend){
                maximum++;
                ans.add(act[i][0]);
                lastend = act[i][2];
            }
        }

        for(int i =0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
        System.out.println("max activites performed will be "+maximum);
    }
    public static void main(String[] args){
        int[] start = {1,0,8,3,5,5};
        int[] end = {2,6,9,4,7,9};

        activity(start,end);
    }

}