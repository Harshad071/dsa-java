class Stacks{
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head = null;

    public static class Stack{
        public static boolean isEmpty(){
            return head == null;
        }
        public static void push(int data){
            Node newnode = new Node(data);
            if(isEmpty() == true){
                head = newnode;
                return;
            }
            newnode.next = head;
            head = newnode;
        }
        public static int pop(){
            if(isEmpty()==true){
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }
        public static int peek(){
            if(isEmpty() == true){
                return -1;
            }
            int top = head.data;
            return top;
        }
    }
    public static void main(){
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while(s.isEmpty() != true ){
            System.out.println(s.peek());
            s.pop();
        }
    }
}