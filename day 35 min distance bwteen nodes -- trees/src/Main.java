import java.lang.reflect.Array;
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
    public static Node lca(Node root, int p, int q) {
        if(root == null || root.data == p || root.data ==q){
            return root;
        }
        Node left = lca(root.left,p,q);
        Node right = lca(root.right,p,q);

        if(right == null){
            return left;
        }
        if(left == null){
            return right;
        }

        return root;
    }
    public static int distance(Node root, int n){
        if(root == null){
            return -1;
        }

        if(root.data == n){
            return 0;
        }

        int left = distance(root.left,n);
        int right = distance(root.right,n);

        if(left != -1){
            return left + 1;
        }

        if(right != -1){
            return right + 1;
        }

        return -1;
    }

    public static int mindistance(Node root, int n1, int n2){
        Node lca = lca(root, n1, n2);
        int dist1 = distance(lca,n1);
        int dist2 = distance(lca,n2);

        return dist1 + dist2;
    }

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(3);
        root.left.right = new Node(4);
        root.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        Node ans = lca(root, 6,7);

        System.out.println(ans.data);
        System.out.println(mindistance(root,3,7));

    }
}
