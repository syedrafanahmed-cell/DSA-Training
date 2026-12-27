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

class RemoveDuplicatesInLinkedList
{
    Node head = null;
    public void Removedup()
    {
        
        Node curr = head;
        while(curr!=null && curr.next!=null)
        {
            if(curr.data==curr.next.data)
            {
                curr.next=curr.next.next;
            }
            else
            {
                curr = curr.next;
            }
        }
    }



    public static void main(String args[])
    {
        Node head = null;

        Node b1 = new Node(10);
        Node b2 = new Node(20);
        Node b3 = new Node(20);
        Node b4 = new Node(30);
        Node b5 = new Node(40);
        Node b6 = new Node(40);

        head = b1;

        b1.next = b2;
        b2.next = b3;
        b3.next = b4;
        b4.next = b5;
        b5.next = b6;
        b6.next = null;

        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();

        RemoveDuplicatesInLinkedList rd = new RemoveDuplicatesInLinkedList();
        rd.head = head;
        rd.Removedup();
        head = rd.head;

        

        temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}
       

        