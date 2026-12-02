class Linkedlist{
    public class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;

    public void addstart(int data){
        Node newnode = new Node(data);
        if(head == null){
            head=tail=newnode;
            return;
        }

        newnode.next = head;
        head = newnode;
    }
    public void print(){
        Node temp=head;

        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.print("null");
    }
    public int lsize(){
        int size=0;
        Node temp = head;
        while(temp !=  null){
            temp=temp.next;
            size++;
        }
        return size;

    }
    public void deleteNthLast(int n){
        int size=0; //----------------------------------------
        Node temp = head; //                                 |
        while(temp !=  null){//                              |--calculates size
            temp=temp.next;//                                |
            size++; //----------------------------------------
        }
        if (n == size){
            head = head.next;
            return;
        }
        Node prev = head;
        int i = 1;
        while(i < size-n){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;


    }
    public void optimised(int n){

        Node fast = head;
        Node slow = head;

        // move fast n steps ahead
        for(int i = 0; i < n; i++){
            fast = fast.next;
        }

        // if deleting head
        if(fast == null){ // if i<n reaches last that means we fast is null
            head = head.next;
            return;
        }

        // move both pointers
        while(fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }

        // delete node
        slow.next = slow.next.next;
    }
    public static void main(){
        Linkedlist ll = new Linkedlist();
        ll.addstart(1);
        ll.addstart(2);
        ll.addstart(3);
        ll.addstart(4);
        ll.addstart(5);
        ll.addstart(6);
        ll.print();
        System.out.println();
        System.out.println(ll.lsize());
        ll.deleteNthLast(3);
        ll.print();
    }
}