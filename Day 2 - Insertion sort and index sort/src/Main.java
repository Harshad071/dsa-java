import java.util.*;

class main {


    public static void InsertionSort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {

            int curr = arr[i];
            int prev = i - 1;

            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;

            }
            arr[prev+1]= curr;

        }
        System.out.println("Insertion Sort ");
    }

    public static void Printarr(int arr[]) {
        for (int i = 0; i < arr.length ; i++) {
            System.out.print(" " + arr[i]);
        }
    }

    public static void CountingNumbersArray(int arr[]){
        int largest = arr[0];
        for (int i =0 ; i<arr.length ; i++){
            if (largest < arr[i]){
                largest = arr[i];

            }

        }
        int count[] = new int [largest +1];

        for ( int i =0 ; i< arr.length; i++){
            count[arr[i]]++;
        }
        for (int i = 0; i < count.length;i++){
            System.out.println("At index " + i + " -> " + count[i]);
        }
    }

    public static void main() {

        int arr[] = {1, 0, 3, 2, 4 , 100 , 90 , 10  , 20 , 5 , 7, 101};
        int testarr[] = {1, 0, 3, 2, 4 , 100 , 90 , 10  , 20 , 5 , 7, 101};
        int abc[] = {1,1,2,2,3,4,5,5,2,2};

        InsertionSort(arr);
        Printarr(arr);
        System.out.println();
        System.out.println("using inbuilt sort");
        Arrays.sort(arr);
        Printarr(arr);
        System.out.println();
        System.out.println("starting from index 1 to 5");
        Arrays.sort(testarr,1,5);
        Printarr(testarr);
        System.out.println();
        CountingNumbersArray(abc);




    }
}
