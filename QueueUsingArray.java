class QueueUsingArray
{
    int front = -1;
    int rear = -1;
    int size;
    int[] q = new int[this.size];
    public QueueUsingArray(int size)
    {
        this.size = size;
        this.q = new int[this.size];
    }


    public void enqueue(int data)
    {
    if(rear==size-1)
    {
        System.out.println("Queue Overflow");
    }
    else
    {
        front=0;
        ++rear;
        q[rear] = data;
    }
    }


    public void dequeue()
    {
        if(front==-1)
        {
            System.out.println("Queue UnderFLow");
        }
        else
        {
            front++;
        }
    }
    

    public void display()
    {
        if(rear==-1)
        {
            System.out.println("STack Empty");
        }
        else
        {
            for(int i=front;i<=rear;i++)
            {
                System.out.println(q[i]);
            }
        }
    }

    public static void main(String args[])
    {
        QueueUsingArray q = new QueueUsingArray(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.display();

        System.out.println(".....");

        q.dequeue();
        q.display();

        System.out.println(".....");
    }

}

