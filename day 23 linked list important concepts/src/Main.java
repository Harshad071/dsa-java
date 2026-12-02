class Linkedlist{
    public static class Node{
        int data;
        Node next;

        public Node(int data){              //constructor
            this.data = data;
            this.next = null;               //at start node will be pointing to null so next is null
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addfirst(int data){  //add data from first
        //step 1 create new node
        Node newnode = new Node(data);
        size++;
        //edge case where head and tail is same
        if(head == null){//means head points to null so tail and head is same
            head=tail=newnode;
            return;
        }
        //step 2 new node next = head
        newnode.next = head;
        //step 3 head = new node
        head=newnode;

    }
    public void addlast(int data){
        //step 1 create new node
        Node newnode = new Node(data);
        size++;
        //edge case same as previous
        if(head==null){
            head=tail=newnode;
            return;
        }
        //step 2 tail.next = new node
        tail.next = newnode;
        //step 3 tail=newnode
        tail= newnode;
    }
    public void print(){
        //edge case where linked list is empty
        if(head==null){
            System.out.println("Linked list is empty");
            return;
        }
        //steap 1 , temp point to head
        Node temp = head;
        // run loop till temp not reaches null or final
        while(temp != null){
            //print data
            System.out.print(temp.data+"->");
            //then initialise temp to that node next (next = data of next node)
            temp = temp.next;
        }
        System.out.println("Null");

    }
    public void addmiddle(int idx, int data){
        //edge case if index = 0 , which means adding at first only
        if(idx==0){
            addfirst(data);
            return;
        }
        //step 1 create new node
        Node newnode = new Node(data);
        size++;
        //point node temp=head
        Node temp = head;
        //i to keep track of index
        int i =0;
        while(i<idx-1){ //step 2 go till only idx - 1 (i<idx-1 because we are incrmenting value of i)
            temp = temp.next; //move temp forward
            i++;
        }
        //step 3 newnode.next = temp.next (because temp.next stores reference of newnode+1)
        newnode.next = temp.next;
        //step 4 temp.next=newnode
        temp.next = newnode;
    }
    public void removefirst(){
        if(size == 0){
            System.out.println("Linked list is empty");
            return;
        }else if(size ==1){ // single node which has same head and tail
            head = tail = null;
            size=0;
            return;
        }
        head = head.next;
        size--;

    }
    public void removelast(){
        if(size==0){
            System.out.println("Linked list is empty");
            return;
        }else if(size==1){
            head=tail=null;
            size=0;
            return;
        }

        Node prev = head;
        for(int i =0;i<size-2;i++){
            prev = prev.next;
        }
        //step 2 previous.next = null
        prev.next = null;
        //step 3 tail = previous
        tail=prev;
        size--;
        return;
    }
    public int iterativesearch(int key){
        Node temp=head;
        int idx = 0;
        while(temp != null){
            if(temp.data == key){
                return idx;
            }
            idx++;
            temp=temp.next;
        }
        return -1;
    }
    public void reverse(){
        Node prev = null;
        Node curr = head;
        Node next;
        tail = head; // old head becomes new tail , for eg , 1 comes at last becoming taik
        while(curr != null){
            next = curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;  // prev will be the old tail (5) after curr reaches null (at last)
    }

    public static void main(String[] args){
        Linkedlist ll = new Linkedlist();
        ll.print();
        ll.addfirst(1);
        ll.print();
        ll.addfirst(2);
        ll.print();
        ll.addlast(3);
        ll.print();
        ll.addlast(4);
        ll.print();
        ll.addmiddle(2,6);
        ll.print();
        System.out.println(ll.size);
        ll.removefirst();
        ll.print();
        System.out.println(ll.size);
        ll.removelast();
        ll.print();
        System.out.println(ll.size);
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addfirst(4);
        ll.addfirst(5);
        ll.print();
        System.out.println(ll.iterativesearch(2));
        System.out.println(ll.iterativesearch(22));
        ll.reverse();
        ll.print();
    }

}