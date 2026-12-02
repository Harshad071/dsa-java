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
    public static void lca(Node root , int n1, int n2){
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getpath(root, n1, path1);
        getpath(root, n2, path2);

        Node lca = null;
        for(int i =0;i < path1.size() && i< path2.size() ; i++){
            if(path1.get(i) == path2.get(i)){
                lca = path1.get(i);

            }else{
                break;
            }
        }
        System.out.println(lca.data);


    }
    public static boolean getpath(Node root , int n, ArrayList<Node> path){

        if(root == null){
            return false;
        }
        path.add(root); //first add root in path

        if(root.data == n){
            return true;
        }
        boolean leftfound = getpath(root.left, n,path);
        boolean rightfound = getpath(root.right , n, path);

        if(leftfound || rightfound){
            return true;
        }
        path.remove(path.size()-1); //backtracking if no n found at root

        return false;
    }
    public Node lowestCommonAncestor(Node root, Node p, Node q) {

        if(root == null || root == p || root ==q){
            return root;
        }
        Node left = lowestCommonAncestor(root.left,p,q);
        Node right = lowestCommonAncestor(root.right,p,q);

        if(right == null){
            return left;
        }
        if(left == null){
            return right;
        }

        return root;
    }
//    For 4 and 7:
//
//    The left subtree returns node 4, and the right subtree returns node 7.
//    Node 1 receives a non-null value from both sides, meaning one target was found in each subtree.
//    Therefore, node 1 is the first common node where both paths meet, so it is the LCA.

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(3);
        root.left.right = new Node(4);
        root.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        lca(root, 6,7);

    }
}
