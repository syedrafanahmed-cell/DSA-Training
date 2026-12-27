class Node
{
    int data;
    Node left;
    Node right;
    public Node(int data)
    {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class binaryTree
{
    public void preorder(Node root)
    {
        if(root==null)
        {
            return ;
        }
        else
        {
            System.out.println(root.data);
            preorder(root.left);
            preorder(root.right);
        }
    }

    public void inorder(Node root)
    {
        if(root==null)
        {
            return ;
        }
        else
        {
            inorder(root.left);
            System.out.println(root.data);
            inorder(root.right);
        }
    }

    public void postorder(Node root)
    {
        if(root == null)
        {
            return ;
        }
        else
        {
            postorder(root.left);
            postorder(root.right);
            System.out.println(root.data);
        }
    }

    public int height(Node root)
    {
        if(root == null)
        {
            return -1;
        }
        else
        {
            int lst = height(root.left);
            int rst = height(root.right);
            int height = Math.max(lst,rst)+1;
            return height;

        }
    }

    public void 


    public static void main(String args[])
    {
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(40);
        root.left.right = new Node(50);
        root.right.left = new Node(60);
        root.right.right = new Node(70);

        binaryTree bt = new binaryTree();

        bt.preorder(root);

        System.out.println("......");

        bt.inorder(root);

        System.out.println("......");

        bt.postorder(root);

        System.out.println(".......");

        System.out.println("Height is : "+bt.height(root));

        
    }
}
