class Node
{
    int data;
    Node next = null;
    Node prev = null;
    
    public Node(int data)
    {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class DoubleLinkedListOperation
{
    Node head = null;
    Node tail = null;
    public void iab(int data)
    {
        Node newnode = new Node(data);
        if(head==null)
        {
            head = newnode;
            tail = newnode;
        }
        else
        {
            newnode.next = head;
            head.prev = newnode;
            head = newnode;
        }
    }

    public void iaposition(int data,int pos)
    {
        Node newnode = new Node(data);
        if(head==null)
        {
            head = newnode;
            tail = newnode;
        }
        else if (head != null && pos==0)
        {
            newnode.next = head;
            head.prev = newnode;
            head = newnode;
        }
        else if(head!=null && pos>0)
        {
            Node curr = head;
            int count = 0;
            while(curr!=null && count<pos-1)
            {
                newnode.next = curr.next;
                curr.next = newnode;
                newnode.prev = curr;
            }
        }
    }

    public void dab()
    {
        if(head==null)
        {
            System.out.println("Empty LL");
        }
        else
        {
            Node temp = head;
            head = temp.next;
            head.prev = temp;
        }
    }

    public void daposition(int pos)
    {
        if(head==null)
        {
            System.out.println();
        }
        else if (head!=null && pos==0)
        {
            Node temp = head;
            head = temp.next;
        }
        else if(head!=null && pos>0)
        {
            Node curr = head;
            int count = 0;
            while(curr!=null && count<pos-1)
            {
                curr = curr.next;
                count++;
                if(curr!=null)
                {
                    curr.next = curr.next.next;
                }
            }
        }
    }

    public void display()
    {
        Node curr = head;
        while(curr!=null)
        {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    public static void main(String args[])
    {
        DoubleLinkedListOperation dll = new DoubleLinkedListOperation();
        dll.iab(10);
        dll.iab(20);
        dll.iab(30);
        dll.iab(40);

       //cls
       //  dll.iaposition(77, 2);



        dll.display();

        System.out.println();

        dll.daposition(2);

        dll.display();
    }

}