
class Main {
    public static void bubbleSort(int arr[]){
        //o(n^2)---> worst cse , , ,o(n^2)-----> best case
        for (int i = 0 ; i < arr.length   ; i++){
            for (int j=0; j<arr.length -1 -i ; j++) {
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("Bubble sort completed .");

    }
    public static void bubbleSortmodified(int arr[]){
        //o(n^2)---> worst cse , , ,o(n)-----> best case
        boolean swapped = false;
        for (int i = 0 ; i < arr.length -1  ; i++){
            for (int j=0; j<arr.length -1 -i ; j++) {
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1] = temp;
                    swapped=true;
                }
            }
            if(swapped == false){
                break;
            }
        }
        System.out.println("Bubble sort completed .");

    }
    public static void selectionSort(int arr[]){


        for( int i = 0;i<arr.length-1;i++){
            int k = i;
            for (int j = i+1 ; j < arr.length; j++){
                if (arr[i] > arr[j] ){
                    k = j;
                }

            }
            int temp = arr[k];
            arr[k]=arr[i];
            arr[i]= temp;

        }
        System.out.println("Selection Sort Complete ");


    }
    public static void Display(int arr[]){
        for (int i =0; i < arr.length ; i++){
            System.out.print(" "+ arr[i]);
        }
    }
    public static void main(String[] args) {
        int array[]={1,2,3,4,5,100,200,800 , 11, 12, 13, 14, 15};

        bubbleSort(array);
        Display(array);
        System.out.println(" ");
        selectionSort(array);
        Display(array);
        System.out.println(" ");
        System.out.println("End of code");

    }
}