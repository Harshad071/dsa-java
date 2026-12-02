class Solution {

    // Function to print array elements
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static void quicksort(int nums[] , int si , int ei){
        if(si>=ei){
            return;
        }
        int pidx = quick(nums, si,ei);

        quicksort(nums,si,pidx-1);
        quicksort(nums,pidx+1,ei);
    }
    public static int quick(int nums[],int si , int ei){
        int pivot = nums[ei];
        int i = si-1;
        for(int j = si;j<ei;j++){
            if(nums[j]<pivot){
                i++;
                int temp = nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
            }

        }
        int temp = nums[i+1];
        nums[i+1]=nums[ei];
        nums[ei]=temp;

        return i+1;
    }

    // Main function
    public static void main(String[] args) {
        int arr[] = {10, 9, 8, 5, 4, 3, 2, 6, 7, 7};

        quicksort(arr, 0, arr.length - 1);

        printArr(arr);
    }
}
