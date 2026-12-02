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
    public static void range(Node root , int k1, int k2){
        if(root == null){
            return;
        }

        if(root.data <= k2 && root.data >= k1){
            range(root.left, k1,k2);
            System.out.println(root.data);
            range(root.right, k1,k2);
        }else if(root.data >= k1){
            range(root.left, k1, k2);
        }else{
            range(root.right, k1,k2);
        }
    }

    public static Node createBST(){
        //        4
        //      /   \
        //     2     6
        //    / \   / \
        //   1   3 5   7

        Node root = new Node(4);

        root.left = new Node(2);
        root.left.left = new Node(1);
        root.left.right = new Node(3);

        root.right = new Node(6);
        root.right.left = new Node(5);
        root.right.right = new Node(7);

        return root;
    }

    public static void main(String[] args){

        Node root;

        // ==========================
        // CASE 1 : Delete Leaf Node
        // Deleting 1
        //
        //        4
        //      /   \
        //     2     6
        //    / \   / \
        //   1   3 5   7
        //
        // 1 has no children
        // Simply remove it.
        // ==========================

        root = createBST();

        range(root , 7, 7);


    }
}