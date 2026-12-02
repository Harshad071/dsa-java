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

    static int ans = -1;

    static int kthAncestor(Node root, int target, int k) {
        if (root == null) return -1;

        if (root.data == target) return 0;

        int left = kthAncestor(root.left, target, k);
        int right = kthAncestor(root.right, target, k);

        int dist = Math.max(left, right);

        if(left == -1 && right ==-1){
            return -1;
        }
        if (dist + 1 == k) {
            ans = root.data; // stores kth node value
        }
        return dist + 1;

    }

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(3);
        root.left.right = new Node(4);
        root.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println(kthAncestor(root,2, 3));
    }
}
