class Linkedlist {
    public class Node {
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

    public void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
    }
    public Node findmid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;

    }
    public boolean palindrom(){
        //base case
        if(head == null || head.next == null){
            return true;
        }
        Node midnode = findmid(head);

        //reverse ll from midnode

        Node prev = null;
        Node curr = midnode;
        Node temp = null;

        while(curr != null){
            temp = curr.next;
            prev = curr.next;
            prev = curr;
            curr = temp;
        }

        Node right = prev; //because curr becomes null so prev is last there so we have to make it head;
        Node left = head;

        //check if left half is required to left
        while(right != null){
            if(right.data != left.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
    public static void main(){
        Linkedlist ll = new Linkedlist();
        ll.addstart(1);
        ll.addstart(2);
        ll.addstart(3);
        ll.addstart(2);
        ll.addstart(1);

        ll.print();
        System.out.println();
        System.out.println("Is this linked list palindrome ? . " + ll.palindrom());
        ll.print();
    }
}