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
    static class info{
        int hd;
        Node root;

        public info(Node root, int hd){
            this.hd = hd;
            this.root = root;
        }
    }
    public static void top(Node root){
        Queue<info> q = new LinkedList<>();
        HashMap<Integer,Node> map = new HashMap<>();
        int min = 0, max = 0;

        q.add(new info(root,0));
        q.add(null);

        while(!q.isEmpty()){
            info curr = q.remove();

            if(curr == null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                if(!map.containsKey(curr.hd)){
                    map.put(curr.hd ,curr.root);
                }
                if(curr.root.left != null){
                    q.add(new info(curr.root.left , curr.hd-1));
                    min = Math.min(min, curr.hd-1);
                }

                if(curr.root.right != null){
                    q.add(new info(curr.root.right, curr.hd+1));
                    max = Math.max(curr.hd+1, max);
                }
            }
        }
        for(int i =min;i<=max;i++){
            System.out.print(map.get(i).data);
        }
    }
    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(3);
        root.left.right = new Node(4);
        root.right = new Node(5);

        top(root);
    }
}