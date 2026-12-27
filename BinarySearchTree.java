class Node
{
    int data;
    Node left;
    Node right;
    public Node(int data)
    {
        this.data=data;
        this.left=null;
        this.right=null;

    }
}

class BinarySearchTree
{
    public Node InsertBST(Node root,int data)
    {
        Node newnode = new Node(data);
        if(root==null)
        {
            root=newnode;
        }
        else
        {
            if(data>root.data)
            {
                root.right = InsertBST(root.right,data);
            }
            if(data<root.data)
            {
                root.left = InsertBST(root.left,data);
            }
        }
        return root;
    }

    public Boolean SearchBST(Node root,int target)
    {
        if(root.data==target)
        {
            return true;
        }
        else
        {
            if(target<root.data)
            {
                return SearchBST(root.left,target);
            }
            if(target>root.data)
            {
                return SearchBST(root.right,target);
            }
        }
        return false;
    }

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

    public static void main(String args[])
    {
         BinarySearchTree bst = new BinarySearchTree();
         int[] nodes = {10,2,21,4,1,3,45,52,8};
         Node root = null;

         for(int i=0;i<nodes.length;i++)
         {
            root=bst.InsertBST(root,nodes[i]);
         }

         bst.preorder(root);
         
         System.out.println(bst.SearchBST(root, 2));
    }
}