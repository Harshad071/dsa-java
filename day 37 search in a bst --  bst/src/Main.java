class Solution{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static boolean search(Node root, int key){
        if(root == null){
            return false;
        }
        if(root.data == key){
            return true;
        }
        if(root.data < key){
            return search(root.right ,key);
        }else{
            return search(root.left,key);
        }

    }
    public static void main(String[] args){

        // Create root
        Node root = new Node(4);

        // Left subtree
        root.left = new Node(2);
        root.left.left = new Node(1);
        root.left.right = new Node(3);

        // Right subtree
        root.right = new Node(6);
        root.right.left = new Node(5);
        root.right.right = new Node(7);

        System.out.println(search(root,11));
    }
}