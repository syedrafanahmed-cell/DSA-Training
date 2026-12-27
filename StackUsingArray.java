class StackUsingArray
{
    int top = -1;
    int size;
    int stack[];
    public StackUsingArray(int size)
    {
        this.size = size;
        this.stack = new int[this.size];

    }

    public void push(int data)
    {
        if(top==size-1)
        {
            System.out.println("Stack Overflow");
        }
        else
        {
            ++top;
            stack[top] = data;
        }
    }

    public void pop()
    {
        if(top==-1)
        {
            System.out.println("Stack Overflow");
        }
        else
        {
            top--;
        }
    }

    public void peek()
    {
        if(top==-1)
        {
            System.out.println("Stack Empty");
        }
        else
        {
            System.out.println("Value of peek is :"+stack[top]);
            
        }
    }

    public boolean isEmpty()
    {
        if(top==-1)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public void size()
    {
        if(top==-1)
        {
            System.out.println("0");
        }
        else
        {
            System.out.println(top+1);
        }
    }

    public void display()
    {
        if(top==-1)
        {
            System.out.println("Stack Empty");
        }
        else
        {
            for(int i = top;i>=0;i--)
            {
                System.out.println(stack[i]);
            }
        }
    }


    public static void main(String args[])
    {
        StackUsingArray st = new StackUsingArray(5);

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        

        st.display();
        System.out.println();

        st.pop();
        st.display();
        System.out.println();

        st.peek();

        st.isEmpty();

        st.size();
        
    }

}