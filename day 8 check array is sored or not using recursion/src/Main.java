class solution{
    public static void main(){
        int[] arr={1,2,3,4,5,4,3,2,1};

        System.out.println(Sorted(arr,0));


    }
    public static boolean Sorted(int[] arr, int i){
        if (i==arr.length-1){
            return true;
        }
        if (arr[i] > arr[i+1]){
            return false;
        }else{
            return Sorted(arr,i+1);

        }




    }
}