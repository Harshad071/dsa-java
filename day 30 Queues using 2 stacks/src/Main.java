import java.util.*;

class Solution{
    static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static void add(int data){
            while(!s1.isEmpty()){ //transfer elements from stack1 to stack 2
                s2.push(s1.pop());
            }
            s1.push(data); // push data at bottom of stack 1

            while(!s2.isEmpty()){  // transfer elements from s2 to s1
                s1.push(s2.pop());
            }
        }
        public static int remove() {
            if(s1.isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return s1.pop();
        }
        public static int peek(){
            if(s1.isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return s1.peek();
        }
        public static boolean isEmpty(){
            return s1.isEmpty();
        }

    }
    public static void main(String[] args){
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());

        while(!q.isEmpty()){
            System.out.print(q.peek()+" ");
            q.remove();
        }
    }
}