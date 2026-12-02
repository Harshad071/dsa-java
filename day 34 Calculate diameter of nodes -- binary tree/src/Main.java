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
    public static int height1(Node root){
        if(root == null){
            return 0;
        }
        int leftheight = height1(root.left);
        int rightheight = height1(root.right);

        int height = Math.max(leftheight, rightheight) +1;

        return height;
    }

    public static int diameter1(Node root){
        if(root == null){
            return 0;
        }
        int leftdiam = diameter1(root.left); // calculates diameter at each subtree
        int leftheight = height1(root.left);
        int rightdiam = diameter1(root.right);
        int rightheight = height1(root.right);

        int selfdiam = leftheight+rightheight+1;

        return Math.max(selfdiam,Math.max(leftdiam,rightdiam));
    }

    static class info{
        int diam;
        int height;

        public info(int a, int b){
            this.diam = a;
            this.height = b;
        }
    }
    public static info diameter(Node root){
        if(root ==  null){
            return new info(0,0);
        }
        info leftdiam = diameter(root.left); //this stores informaation of left side of node
        info rightdiam = diameter(root.right); // this stores information of right side of nofr

        int diam = Math.max(Math.max(leftdiam.diam, rightdiam.diam) , leftdiam.height + rightdiam.height +1);

        int height = Math.max(leftdiam.height, rightdiam.height )+1;

        return new info(diam,height);
    }

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println(height1(root));
        System.out.println(diameter1(root));
        System.out.println(diameter(root).diam);

    }
}

