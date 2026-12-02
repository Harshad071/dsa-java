import java.awt.geom.Line2D;

class Linkedlist {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public void addstart(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = tail = newnode;
            return;
        }

        newnode.next = head;
        head = newnode;
    }

    public static boolean detectcycle(Node head){
        Node slow = head;
        Node fast = head;

        while (fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        Linkedlist ll = new Linkedlist();

        Node head = new Node(1);
        Node temp = new Node(2);

        head.next = temp;
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = temp; // cycle created

        System.out.println("Is there a cycle? " + detectcycle(head));


    }
}