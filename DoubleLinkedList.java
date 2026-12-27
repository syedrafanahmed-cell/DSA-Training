class Node
{
    int data;
    Node next = null;
    Node pnext = null;
    public Node(int data)
    {
        this.data = data;
        this.next = next;
        this.pnext = pnext;
    }
}

class DoubleLinkedList
{
    public static void main(String args[])
    {
        Node head = null;
        Node tail = null;

        Node b1 = new Node(10);
        Node b2 = new Node(20);
        Node b3 = new Node(30);
        Node b4 = new Node(40);

        head = b1;
        tail = b4;

        b1.next = b2;
        b2.pnext = b1;
        b2.next = b3;
        b3.pnext = b2;
        b3.next = b4;
        b4.pnext = b3;
        b4.next = null;

        Node temp1 = tail;
        Node temp2 = head;


        while(temp1!=null)
        {
            System.out.print(temp1.data+" ");
            temp1 = temp1.pnext;
            
        }
        System.out.println();
        while(temp2!=null)
        {
            System.out.print(temp2.data+" ");
            temp2 = temp2.next;

        }
    }
}