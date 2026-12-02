class solution{
    public static void merge(String arr[], int si, int ei){
        if(si >= ei){
            return;
        }

        int mid = si + (ei-si)/2;
        merge(arr,si,mid); //left
        merge(arr,mid+1, ei);//right


        merging(arr,si ,ei, mid);
    }
    public static void merging(String arr[], int si , int ei , int mid){

        int i = si;
        int j = mid+1;
        int k = 0;

        String temp[] = new String[ei-si+1];

        while(i<=mid && j<=ei) {
            if (arr[i].trim().compareToIgnoreCase(arr[j].trim()) <= 0) {
                temp[k++] = arr[i++];

            } else {
                temp[k++] = arr[j++];

            }
        }


        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while(j<=ei){
            temp[k++]=arr[j++];
        }

        for(int t = 0;t<temp.length;t++){
            arr[t+si]=temp[t];
        }

    }
    public static void printarr(String arr[]){
        for (int i=0;i<arr.length;i++){
            System.out.println(" "+arr[i]);
        }
    }
    public static void main(){

        String arr[] = {"rare","  harshad" ,"  manoj" ," Veer" , "andy" ,"arnav" , "arnob"};
        merge(arr,0,arr.length-1);
        printarr(arr);
    }
}