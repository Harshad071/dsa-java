import java.util.Arrays;
import java.util.Collections;

class Solution{
    public static void main(String[] args){

        Integer[] vert = {2,1,3,1,4};
        Integer[] hori = {2,1,4};

        int h= 0, v = 0; // two pointers to check which has higher value
        int cost = 0; // to calculate total cost

        Arrays.sort(vert, Collections.reverseOrder());
        Arrays.sort(hori, Collections.reverseOrder());

        int hp = 1 , vp = 1; //horizontal and vertical peices will be one at start

        while(v < vert.length && h<hori.length){
            if(vert[v] >= hori[h]){
                cost += vert[v] * hp; // cost formula will be number * total horizontal pieces
                vp++;
                v++;
            }else{
                cost += hori[h] * vp;
                hp++;
                h++;
            }
        }
        while(v < vert.length){
            cost += vert[v]*hp; // cost formula will be number * total horizontal pieces
            vp++;
            v++;
        }
        while(h < hori.length){
            cost += hori[h] * vp;
            hp++;
            h++;
        }
        System.out.println("Total cost is "+ cost);
    }
}
