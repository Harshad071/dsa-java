class LinkedList{
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public Node Getmid(Node head){
        Node slow = head;
        Node fast = head.next; // fast = head.next gives left-middle in even lists, ensuring proper balanced split in merge sort

        while(fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;
        return mid;
    }
    public Node mergeSort(Node head){
        if(head==null || head.next == null){
            return head;
        }
        Node LeftHead = head;
        Node mid = Getmid(head);
        Node RightHead = mid.next;
        mid.next = null;

        Node Left = mergeSort(LeftHead);
        Node Right = mergeSort(RightHead);

        return merge(Left,Right);
    }
    public Node merge(Node head, Node RightHead){
        Node aux = new Node(-1);
        Node temp = aux;

        while(head != null && RightHead != null){
            if(head.data <= RightHead.data){
                temp.next = head;
                head = head.next; //move forward in left list;(i++)
                temp = temp.next; //move forward with temp ;(temp++)
            }else{
                temp.next = RightHead ;
                RightHead = RightHead.next; //move forward in left list;(j++)
                temp = temp.next;
            }
        }
        while(head != null){
            temp.next = head;
            head = head.next; //move forward in left list;(i++)
            temp = temp.next; //move forward with temp ;(temp++)
        }
        while(RightHead != null){
            temp.next = RightHead;
            RightHead = RightHead.next; //move forward in left list;(j++)
            temp = temp.next;
        }

        return aux.next;

    }
    public void main(){
        Node head = new Node(5);
        head.next = new Node(4);
        head.next.next = new Node(2);
        head.next.next.next = new Node(3);
        head.next.next.next.next = new Node(1);

        head = mergeSort(head);

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }

    }
}