import java.util.Arrays;
import java.util.Comparator;

class Solution{
    public static void knapsack(int[] values, int[] weight, int capacity){
        double[][] ratio = new double [values.length][2];

        for(int i = 0;i<values.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=values[i]/(double)weight[i]; //we uses doubles because less then 1 values like 0.2 r likewise should be stored and not ignored as 0 while sorting
        }

        Arrays.sort(ratio, Comparator.comparingDouble(o->o[1]));

        double max = 0;

        for(int i = values.length-1 ; i>= 0;i--){
            int idx = (int)ratio[i][0];
            if(capacity >= weight[idx]){

                capacity -= weight[idx];
                max += values[idx];
            }else{
                max += (capacity * ratio[i][1]);
                capacity = 0;
                break;
            }
        }
        System.out.println("Max value is "+ max);
    }
    public static void main(String[] args){
        int[] values = {60,100,120};
        int[] weights ={10,20,30};
        int weight = 50;

        knapsack(values,weights,weight);
    }
}
