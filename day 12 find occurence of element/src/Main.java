class Solution{

    public static void occurence(int arr[], int key,int i){
        //base
        if(i==arr.length){

            return;

        }
        //kaam
        if (arr[i]==key){
            System.out.print(i);
        }
        occurence(arr,key,i+1);



    }
    public static void main(){
        int arr[] = {3,2,4,5,6,2,7,2,2};
        int key =2;
        occurence(arr, key, 0);


    }
}