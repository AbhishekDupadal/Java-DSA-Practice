package DSA.StackUsingLL;

public class StackLL 
{
    Node top;

    StackLL()
    {
        top = null;
    }

    // Push
    public void push(int value)
    {
        Node newNode = new Node(value);

        newNode.next = top;

        top = newNode;

        System.out.println(value + "Pushed");
    }

    //pop
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = top.data;

        top = top.next;

        return value;
    }

    //Peak

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack Is Empty");
            return -1;

        }

        return top.data;
    }

    //Peak At Position 
    // Position starts from 1 (top = posn 1)
    public int peek(int position)
    {
        if(position <= 0)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        Node temp = top;

        int count = 1;

        while(temp != null && count < position)
        {
            temp = temp.next;
            count++;
        }
        if(temp == null)
        {
            System.out.println("Position does not exist");
            return -1;

        }
        return temp.data;

    }

    //isEmpty()

    public boolean isEmpty()
    {
        return top == null;
    }

    //display()

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.println("Top");

        Node temp = top;

        while(temp != null)
        {
            System.out.println("| " + temp.data+" |");
            System.out.println("---------------");

            temp = temp.next;
        }
    }
}
