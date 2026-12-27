class Node
{
    int data;
    Node next = null;
    public Node(int data)
    {
        this.data = data;
        this.next = null;

    }
}

class SingleLinkedListOperation
{
    Node head = null;

    // Insert at begning
   public void iab(int data)
   {
        Node newnode = new Node(data);
        if(head==null)
        {
            System.out.println("Empty LL");
        }
        else
        {
            newnode.next = head;
            head = newnode;
        }
   }


   

    //Insert at position
    public void iaposition(int data,int pos)
    {
        Node newnode = new Node(data);
        {
           if(head == null)
           {
                System.out.println("Empty LL");
           }
           else if(head!=null && pos==0)
           {
            newnode.next = head;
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
            }
           
            }
        
        }
    }


    public void display()
    {
        Node curr = head;
        while(curr != null)
        {
            System.out.println(curr.data);
            curr = curr.next;
        }
    }

    public static void main(String args[])
    {
        SingleLinkedListOperation sll = new SingleLinkedListOperation();
        sll.iab(10);
        sll.iab(20);
        sll.iab(30);
        sll.iab(40);

        sll.iaposition(99, 2);
       

        sll.display();
    }
}
