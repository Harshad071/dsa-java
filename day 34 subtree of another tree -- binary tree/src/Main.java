import java.util.*;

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
    public static boolean isIdentical(Node root, Node subroot){
        if(root == null && subroot == null){
            return true;
        }else if(root == null || subroot == null){
            return false;
        }else if(root.data != subroot.data){
            return false;
        }

        if(!isIdentical(root.left, subroot.left)){ //recursion
            return false;
        }
        if(!isIdentical(root.right,subroot.right)){ //recursion
            return false;
        }
        return true;
    }
    public static boolean isSubroot(Node root, Node subroot){
        if(root == null){
            return false;
        }
        if(root.data == subroot.data){
            if(isIdentical(root, subroot)){
                return true;
            }
        }
        return isSubroot(root.left,subroot) || isSubroot(root.right,subroot); // left || right
    }
    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.left = new Node(7);
        root.left.left.left = new Node(8);

        Node subRoot = new Node(2);
        subRoot.left = new Node(4);
        subRoot.right = new Node(5);
        subRoot.left.left = new Node(8);

        System.out.println(isSubroot(root,subRoot));
    }
}