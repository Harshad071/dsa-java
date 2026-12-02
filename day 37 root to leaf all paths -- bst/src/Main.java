import java.util.ArrayList;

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
    public static void roottoleaf(Node root , ArrayList<Integer> path){
        if(root == null){
            return;
        }
        path.add(root.data);
        if(root.left == null && root.right == null){
            printpath(path);
            System.out.println();
        }

        roottoleaf(root.left, path);
        roottoleaf(root.right , path);
        path.remove(path.size()-1);
    }
    public static void printpath(ArrayList<Integer> path){
        for(int i=0;i<path.size();i++){
            System.out.print(path.get(i));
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
        ArrayList<Integer>path = new ArrayList<>();

        roottoleaf(root, path);


    }
}