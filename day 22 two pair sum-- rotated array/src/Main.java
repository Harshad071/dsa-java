import java.util.*;

class Solution{
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(9);
        list.add(10);
        list.add(11);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        int target = 15;
        int[] result = rotatedtwosum(list, target);

        System.out.println(Arrays.toString(result));


    }
    public static int[] rotatedtwosum(ArrayList<Integer> list, int target){
        int n = list.size();
        int right = 0;

        for(int i =0;i<list.size()-1;i++){
            if(list.get(i+1)<list.get(i)){
                right = i;
                break;
            }
        }
        int left = (right+1) % n;

        while(left!=right){
            int leftpoint = (left+1)%n;
            int rightpoint = (n+right-1)%n;

            if(list.get(left)+list.get(right) == target){
                return new int[]{left,right};
            }else if(target > list.get(left)+list.get(right)){
                left = leftpoint;
            }else{
                right = rightpoint;
            }
        }
        return new int[]{-1,-1};
    }
}
   /*
    =========================================================
    2. PAIR SUM IN SORTED ROTATED ARRAY
    =========================================================

    Example rotated array:
    [9, 10, 11, 1, 2, 3, 4]

    Original sorted array:
    [1, 2, 3, 4, 9, 10, 11]

    Steps:
    --------------------------------

    1. Find pivot (largest element)
       pivot occurs where:
       arr[i] > arr[i+1]

    Example:
    11 > 1 → pivot = index of 11

    2. Initialize pointers

       left  = smallest element
              (pivot + 1) % n

       right = largest element
              pivot

    3. Circular movement using modulo

       Move left forward:
       left = (left + 1) % n

       Move right backward:
       right = (n + right - 1) % n

    This allows pointer movement in circular arrays.

    Time Complexity  : O(n)
    Space Complexity : O(1)
    */