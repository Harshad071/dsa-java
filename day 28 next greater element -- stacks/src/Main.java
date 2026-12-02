import java.util.*;

class Solution{
    public static int[] next(int[] arr){
        Stack<Integer> s = new Stack<>();
        int[] ans = new int[arr.length];
        for(int i = arr.length-1 ; i>=0 ;i--){
            while(!s.isEmpty() && arr[i]>=s.peek()){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i] = -1;
            }else{
                ans[i] = s.peek();
            }
            s.push(arr[i]);
        }
        return ans ;
    }
    public static void main(String args[]){
        int[] arr = {6,8,1,0,3};
        int[] ans = next(arr);

        for(int i = 0; i < ans.length; i++){
            System.out.print(ans[i] + " ");
        }
    }

}
