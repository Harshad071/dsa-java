class LinkedList{
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public Node mid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public Node ZigZag(Node head){

        Node mid = mid(head);

        Node prev = null;
        Node curr = mid.next;
        Node Next = null;
        mid.next = null;


        while(curr != null){
            Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }
        Node Right = prev;
        Node Left = head;

        Node nextR,nextL;


        while(Left != null && Right != null){
            nextL = Left.next;
            Left.next = Right;
            nextR = Right.next;
            Right.next = nextL;

            Left = nextL;
            Right = nextR;

        }
        return head;
    }
    public void print(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.println("Original List:");
        list.print(head);

        head = list.ZigZag(head);

        System.out.println("ZigZag List:");
        list.print(head);
    }

}
