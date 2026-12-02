class Queue {
    static int size;
    static int rear;
    static int[] arr;
    static int front;

    Queue(int n) {
        arr = new int[n];
        size = n;
        rear = -1;
        front = -1;
    }

    public static boolean isEmpty() {
        return rear == -1 && front == -1;
    }

    public static boolean isFull(){
        return (rear+1) % size == front;  //condition to check if fron == rear (is it full or not)
    }

    public static void add(int data) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        if(front == -1){ //if we are adding fist number
            front = 0;
        }
        rear = (rear + 1) % size; // formuls to place rear at correct position
        arr[rear] = data;
    }
    public static int remove(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        int result = arr[front];
        if(front == rear){ //if last elemnt has to be deleted
            rear = front = -1;
        }else{
            front = (front+1) % size;
        }

        return result;
    }

    public static int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty ");
            return -1;
        }
        return arr[front];
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.remove();
        q.remove();
        q.remove();
        System.out.println(q.remove());
        System.out.println(q.peek());

        while(!q.isEmpty()){
            System.out.print(q.peek()+" ");
            q.remove();
        }

    }

}