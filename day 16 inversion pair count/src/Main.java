class Solution {
    public static void main(String[] args) {
        int arr[] = {2, 4, 1, 3, 5};

        // Brute force: print all inversion pairs
        brute(arr);
        System.out.println();

        // Merge sort based inversion count
        int inversion = mergesort(arr, 0, arr.length - 1);
        System.out.println("total inversions are " + inversion);
    }

    // ---------------- BRUTE FORCE ----------------
    // Time: O(n^2)
    // Prints all inversion pairs (i < j && arr[i] > arr[j])
    public static void brute(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    System.out.print("(" + arr[i] + "," + arr[j] + ") ");
                }
            }
        }
    }

    // ---------------- MERGE SORT ----------------
    // Returns total inversions in range [si, ei]
    public static int mergesort(int arr[], int si, int ei) {
        int inversion = 0;

        // Base case: single element → no inversion
        if (si < ei) {
            int mid = si + (ei - si) / 2;

            // Count inversions in left half
            inversion += mergesort(arr, si, mid);

            // Count inversions in right half
            inversion += mergesort(arr, mid + 1, ei);

            // Count cross inversions while merging
            inversion += merge(arr, si, ei, mid);
        }
        return inversion;
    }

    // ---------------- MERGE + COUNT ----------------
    // Merges two sorted halves and counts cross inversions
    public static int merge(int arr[], int si, int ei, int mid) {

        int i = si;        // pointer for left half
        int j = mid + 1;   // pointer for right half
        int k = 0;         // pointer for temp array

        int temp[] = new int[ei - si + 1];
        int inversion = 0;

        // Compare elements of both halves
        while (i <= mid && j <= ei) {

            // No inversion if left element is smaller
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            }
            // Inversion case
            else {
                temp[k++] = arr[j++];

                /*
                 WHY: inversion += (mid - i + 1) ?

                 Example:
                 Left  = [2, 4]
                 Right = [1]

                 i = 0 (2), mid = 1

                 Since 1 < 2,
                 it is smaller than ALL remaining elements in left:
                 [2, 4]

                 Number of such elements = mid - i + 1
                                           = 1 - 0 + 1
                                           = 2

                 Pairs formed:
                 (2,1), (4,1)
                */
                inversion += (mid - i + 1);
            }
        }

        // Copy remaining left elements
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy remaining right elements
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        // Copy sorted temp array back to original array
        for (int t = 0; t < temp.length; t++) {
            arr[si + t] = temp[t];
        }

        return inversion;
    }
}
