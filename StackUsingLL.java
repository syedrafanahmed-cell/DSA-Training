class Node
{
    int data;
    Node next;
    public Node(int data)
    {
        this.data = data;
        this.next = null;
    }

}


class StackUsingLL
{
    Node top = null;
    public void push(int data)
    {
        Node newnode = new Node(data);
        if(top==null)
        {
            top = newnode;
        }
        else
        {
            newnode.next = top;
            top = newnode;
        }
    }

    public void pop()
    {
        if(top==null)
        {
            System.out.println("Stack Underflow");
        }
        else
        {
            Node curr = top;
            top = curr.next;
        }
    }

    public void display()
    {
        Node temp = top;
        while(temp!=null)
        {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public boolean isEmpty()
    {
        if(top==null)
        {
            return true;
        }
        else
        {
            return false;
        }
    }


    public void peek()
    {
        Node curr = top;
        if(curr==null)
        {
            System.out.println("Stack Empty");
        }
        else
        {
            System.out.println(curr.data);
        }
    }

    public static void main(String args[])
    {
        StackUsingLL sll = new StackUsingLL();
        sll.push(10);
        sll.push(20);
        sll.push(30);
        sll.push(40);

        sll.display();

        System.out.println("....");

        sll.pop();
        sll.display();

            System.out.println(".....");

            System.out.println(sll.isEmpty());
           
            System.out.println(".....");
 
            sll.peek();
           

    }
}