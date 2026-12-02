import java.util.ArrayList;

class Solution{
    public static void main(){
        ArrayList<Integer> list = new ArrayList<>();
        //add element O(1)
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);
        //get element by index O(1)
        System.out.println(list.get(0));
        //remove element by index O(n)
        list.remove(0);
        System.out.println(list);
        //set element at index O(n)
        list.add(1);
        list.set(0,2);
        System.out.println(list);
        //contains element O(n)
        System.out.println(list.contains(1));

        //string
        ArrayList<String> list2 =new ArrayList<>();
        list2.add("Harshad");
        System.out.println(list2);

        //check size and print
        for(int i =0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }


    }
}