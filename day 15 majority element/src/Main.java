class solution{
    public static void main(){
        int arr[] = {1,1,1,2,2,2,2};
//        brute(arr);
        int ans = majority(arr);
        System.out.println("Majority element is: " + ans);

    }
    public static void brute(int arr[]){
        if(arr.length == 0){
            return ;
        }
        int element = 0;
        int finalcount =0;
        for(int i =0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count+=1;
                }
                if(count > finalcount){
                    finalcount = count;
                    element=arr[i];
                }
            }
        }
        System.out.println("majority element is " + element + " occured "+ finalcount);
    }
    public static int count(int arr[],int num , int si , int ei){
        int count =0;
        for(int i =si ; i<=ei;i++){
            if(arr[i]==num){
                count++;
            }
        }
        return count;
    }
    public static int majorityelement(int arr[],int si , int ei){
        if(si==ei){//
            return arr[si]; //-----------------------------------
        }//                                                      |
        int mid = si +(ei-si)/2;//                               |
        int left = majorityelement(arr,si ,mid);//               |
        int right = majorityelement(arr,mid+1,ei);//          |===this returns number (num)
//                                                               |
        if(left==right){//                                       |
            return left;//                                       |
        }//=======================================================

        int leftcount = count(arr,left,si,ei);//------|
        //                                            |=====this counts that number ocurence
        int rightcount = count(arr,right,si,ei);//----| (eg left count counts for occurence of 2)
//                                                      {right counts for occrence of 3)
        return leftcount > rightcount ? left : right;//whichever has bigger count that number is written

    }
    public static int majority(int arr[]){
        return majorityelement(arr,0,arr.length-1);
    }

}
//left counts for element in left (number in array at left);
//right counts for element in right (number in array at right)
//if both number are same then we use leftcount (we can also use rightcount---both are same)
//then we check for left number count using leftcount and same with right and rightvount
//then we compare rightcount and leftcount and return left or right which are numbers in array