class LinkedList{
    public class Node{
        int data ;
        Node next;
        Node prev;

        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addfirst(int data){
        Node newnode = new Node(data);
        size++;
        if (head == null){
            head = tail =newnode;
            return;
        }
        newnode.next = head;
        head.prev = newnode;
        head = newnode;
    }
    public void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
    }
    public void addlast(int data){
        Node newnode = new Node(data);
        size++;
        if(head == null){
            head=tail=newnode;
            return;
        }
        tail.next = newnode;
        newnode.prev = tail;
        tail = newnode;
    }
    public int removefirst(){
        if(head == null){
            System.out.println("Doubly linked list empty. ");
            return Integer.MIN_VALUE;
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;
    }
    public int removelast(){
        if(head == null){
            System.out.println("Doubly linked list empty. ");
            return Integer.MIN_VALUE;
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = tail.data;
        tail = tail.prev;
        tail.next = null;
        size--;
        return val;
    }
    public void reverse(Node head){
        Node prev = null;
        Node Next = null;
        Node curr=head;

        while(curr!=null){
            Next = curr.next;
            curr.next = prev;
            curr.prev = Next;

            prev = curr;
            curr = Next;

        }
        LinkedList.head = prev;
    }
    public void main(){
        LinkedList ll = new LinkedList();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addlast(3);
        ll.addlast(4);
        ll.addlast(10);
        print();
        System.out.println();
        ll.removefirst();
        print();
        System.out.println();
        System.out.println(size);
        ll.removelast();
        print();
        System.out.println();
        System.out.println(size);
        reverse(head);
        print();
    }
}