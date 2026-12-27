class Node 
{
    int data;
    Node next = null;
    public Node()
    {
        this.data= data;
        this.next = null;
    }
}


class CheckLinkedListFormCycle
{

    public void checkcycle()
    {
    Node head = null;
    
        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next!=null)
        {
            fast = fast.next.next;
            slow = slow.next;
            if(fast==slow)
            {
                System.out.println("Forms a loop");
            }

        }
        System.out.println("Not forms a cycle");
    }

    public static void main(String args[])
    {

        Node head = null;

        Node b1 = new Node();
        Node b2 = new Node();
        Node b3 = new Node();
        Node b4 = new Node();

        head = b1;

        b1.next = b2;
        b2.next = b3;
        b3.next = b4;
        b4.next = b2;

        CheckLinkedListFormCycle cll = new CheckLinkedListFormCycle();
        cll.checkcycle();


    }
}