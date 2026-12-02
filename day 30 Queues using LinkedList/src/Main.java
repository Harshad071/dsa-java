class QueueL{
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }


    static class Queue{
        static Node head = null;
        static Node tail = null;

        public static boolean isEmpty(){
            return head == null && tail == null;
        }
        public static void add(int data){
            Node newnode = new Node(data);
            if(isEmpty()){ //if we have to insert or add first element
                head = tail = newnode;
                return;
            }
            tail.next = newnode;
            tail = newnode;

        }
        public static int remove(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }

            int front = head.data;
            if(head == tail){ //if we have to remove last element
                head = tail = null;
                return front;
            }
            head = head.next;
            return front;
        }
        public static int peek(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return head.data;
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
            System.out.println();
        }

    }
}