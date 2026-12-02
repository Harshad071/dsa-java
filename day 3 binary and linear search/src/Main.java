class solution{
    public static void LinearSearch(int arr[] , int key){
        for (int i = 0 ; i <= arr.length-1 ; i++){
            if (key == arr[i] ){
                System.out.println("key " + key + " found at index "+ i +" using linear ");
            }
        }
    }
    public static void Binarysearch(int arr[], int key){
        int start = 0;
        int end = arr.length-1;


        while (start <= end){
            // optimized mid formula mid = low + (high - low) / 2
            int mid = (start+end)/2 ;

            if (key == arr[mid] ){
                System.out.println("Key " + key +" found at index "+ mid + " using binary" );
                break;
            }
            if (key > arr[mid] ) {
                start = mid+1;
                }
            else{
                end = mid-1;
            }

        }
    }
    public static void main(){
        int array[] = {1,2,3,4,5,6,9};


        Binarysearch(array , 9);
        LinearSearch(array , 9);
    }
}