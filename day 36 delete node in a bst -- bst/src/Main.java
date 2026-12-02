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
    public static Node delete(Node root , int val){
        if(root == null){
            return null;
        }
        if(root.data > val){
            root.left = delete(root.left,val);
        }else if(root.data < val){
            root.right = delete(root.right, val);
        }else{
            //case 1 No child
            if(root.left == null && root.right == null){
                return null;
            }
            // case 2 only one child
            else if(root.right == null){  //case 2 only one  child is null
                return root.left; //if right is null return left root as parent
            }else if(root.left ==null){
                return root.right; //if left child is null return right root as parent
            }
            // case 3 == both childs
            else{
                Node inosuc = inorders(root.right);
                root.data = inosuc.data;
                root.right = delete(root.right, inosuc.data);

            }
        }
        return root;
    }
    public static Node inorders(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }

    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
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

        System.out.println("Before deleting leaf (1):");
        inorder(root);

        root = delete(root, 1);

        System.out.println("\nAfter deleting leaf (1):");
        inorder(root);


        // ==========================
        // CASE 2 : Delete Node with One Child
        //
        // First delete 7 so that 6 has
        // only one child (5).
        //
        //        4
        //      /   \
        //     2     6
        //          /
        //         5
        //
        // Delete 6
        // Parent directly connects to 5.
        // ==========================

        root = createBST();

        root = delete(root, 7);

        System.out.println("\n\nBefore deleting node with one child (6):");
        inorder(root);

        root = delete(root, 6);

        System.out.println("\nAfter deleting node with one child (6):");
        inorder(root);


        // ==========================
        // CASE 3 : Delete Node with Two Children
        //
        //        4
        //      /   \
        //     2     6
        //          / \
        //         5   7
        //
        // Delete 6
        //
        // Inorder Successor = 7
        //
        // Replace 6 with 7
        // Delete original 7 from right subtree.
        // ==========================

        root = createBST();

        System.out.println("\n\nBefore deleting node with two children (6):");
        inorder(root);

        root = delete(root, 6);

        System.out.println("\nAfter deleting node with two children (6):");
        inorder(root);
    }
}