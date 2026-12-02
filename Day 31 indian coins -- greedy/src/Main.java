import java.util.*;

class SOlution{
    public static void main(String[] args){
        Integer[] coins = {1,2,5,10,20,50,100,500,2000}; //Integer type should be for using sort to use reverseOrder
        int value = 590;
        int count = 0;
        ArrayList<Integer> ans = new ArrayList<>();

        Arrays.sort(coins, Comparator.reverseOrder());

        for(int i =0 ; i<coins.length;i++){
            if(value >= coins[i]){
                while(value >= coins[i]) {
                    count++;
                    ans.add(coins[i]);
                    value -= coins[i];
                }
            }
        }
        System.out.println("Total coins used are " + count );
        System.out.println("Coins used are "+ ans);
    }
}