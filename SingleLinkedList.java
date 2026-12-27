class Node
{
    int data;
    Node next = null;
    public Node(int data)
    {
        this.data = data;
        this.next = next;
    }
}

class SingleLinkedList
{
    public static void main(String args[])
    {
        Node head = null;

        Node b1 = new Node(10);
        Node b2 = new Node(20);
        Node b3 = new Node(30);
        Node b4 = new Node(40);

        head = b1;

        b1.next = b2;
        b2.next = b3;
        b3.next = b4;
        b4.next = null;

        Node temp = head;

        while(temp!=null)
        {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
}