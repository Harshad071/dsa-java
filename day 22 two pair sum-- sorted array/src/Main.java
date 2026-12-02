import java.util.*;

class Solution {

    public static int[] twoSumSorted(ArrayList<Integer> list, int target) {
        int left = 0;
        int right = list.size() - 1;

        while (left < right) {
            int sum = list.get(left) + list.get(right);

            if (sum == target) {
                return new int[]{left, right};
            }
            else if (sum > target) {
                right--;
            }
            else {
                left++;
            }
        }

        return new int[]{-1};
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(2, 7, 11, 15));
        int target = 9;

        int[] result = twoSumSorted(list, target);

        System.out.println(Arrays.toString(result));
    }
}