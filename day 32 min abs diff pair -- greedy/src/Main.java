import java.util.*;

class Solution{
    public static void main(String[] args){
        int[] A = {1,2,3,6,7,5,4};
        int[] B = {2,1,3,4,7,6,5};

        Arrays.sort(A);
        Arrays.sort(B);

        int min = 0;

        for(int i =0;i<A.length;i++){
            min += Math.abs(A[i]-B[i]);
        }

        System.out.println(min);
    }
}
