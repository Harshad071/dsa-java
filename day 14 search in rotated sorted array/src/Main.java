class Solution{
    public static int rotated(int arr[],int target,int si ,int ei){
        if(si>ei){
            return -1;
        }
        int mid = si + (ei-si)/2;
        //base case
        if (arr[mid]==target){
            return mid;
        }
        if(arr[si]<=arr[mid]){ //0 1 2 3 4 5
            if(target<=arr[mid] && target>= arr[si]){
                return rotated(arr,target,si,mid-1);
            }else{
                return rotated(arr,target,mid+1,ei);
            }
        }
        else{ //9 8 7 6 1 2 3 4
            if(target >= arr[mid] && target <= arr[ei]){
                return rotated(arr,target,mid+1,ei);

            }
            else{
                return rotated(arr,target,si,mid-1);
            }

        }
    }
    public static void main(String[] args){
        int arr[]={4,5,0,1,1,2,3};
        int target = rotated(arr,0,0,arr.length-1);
        System.out.println("Target found at "+ target);

    }
}