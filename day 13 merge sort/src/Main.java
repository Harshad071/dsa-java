class Solution {

    // Function to print array
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Merge Sort function (divide the array)
    public static void mergeSort(int arr[], int si, int ei) {

        // Base case: single element is already sorted
        if (si >= ei) {
            return;
        }

        // Find middle index
        int mid = si + (ei - si) / 2;

        // Sort left half
        mergeSort(arr, si, mid);

        // Sort right half
        mergeSort(arr, mid + 1, ei);

        // Merge both sorted halves
        merge(arr, si, mid, ei);
    }

    // Merge two sorted parts of array
    public static void merge(int arr[], int si, int mid, int ei) {

        int i = si;        // pointer for left part
        int j = mid + 1;   // pointer for right part
        int k = 0;         // pointer for temp array

        // Temporary array to store sorted elements
        int temp[] = new int[ei - si + 1];

        // Compare elements from both halves and copy smaller one
        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy remaining elements from left half (if any)
        // Example: left = [5, 9], right already finished
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy remaining elements from right half (if any)
        // Example: right = [7, 8], left already finished
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        // Copy temp array back to original array
        // si is important because merging starts from index si
        for (int t = 0; t < temp.length; t++) {
            arr[si + t] = temp[t];
        }
    }

    // Main function
    public static void main(String args[]) {

        int arr[] = {10, 9, 8, 6, 3, 2, 4};

        mergeSort(arr, 0, arr.length - 1);

        printArr(arr);
    }
}
