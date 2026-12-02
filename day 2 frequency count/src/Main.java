import java.util.Arrays;



class main{
    public static void FrequencyCount(int arr[]){
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i<arr.length ; i++  ){
            largest = Math.max(largest , arr[i]);
        }
        int count[] = new int [largest +1];
        for (int i = 0 ; i<arr.length ; i++){
            count[arr[i]]++;
        }
        for (int i = 0; i<count.length ; i++){
            System.out.println("AT Index "+ i + " -> "+ count[i] );
        }
    }

    public static void frequencyCountOptimised(int arr[]){
        Arrays.sort(arr);
        int count = 1;

        for (int i = 1 ;i<=arr.length ;i++){
            if (i<arr.length && arr[i]==arr[i-1]){
                count++;

            }else{
                System.out.println("Total Frequency of " + arr[i-1] + " -> " + count );
                count = 1;
            }
        }


    }

    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 2, 2, 1, 3, 4, 5, 6, 6, 6, 7, 8, 8, 8};

        // Measure FrequencyCount
        long start1 = System.nanoTime();
        FrequencyCount(arr);
        long end1 = System.nanoTime();
        System.out.println("FrequencyCount Time: " + (end1 - start1) + " ns");

        // Measure frequencyCountOptimised
        long start2 = System.nanoTime();
        frequencyCountOptimised(arr);
        long end2 = System.nanoTime();
        System.out.println("frequencyCountOptimised Time: " + (end2 - start2) + " ns");
    }
}
