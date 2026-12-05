package DSA.StackUsingLL;

public class StackUsingArray 
{
    int [] arr = new int[5];
    int top = -1;

    void push(int value)
    {
        if(top == arr.length-1)
        {
            System.out.println("Stack Overflow");
        }
        else
        {
            top++;
            arr[top] = value;
            System.out.println(value + " Inseted ");
        }

    }
    void pop()
    {
        if(top == -1)
        {
            System.out.println("Stack Underflow");
        }
        else
        {
            System.out.println(arr[top]+ "Deleted");
            top--;
        }
    }
    void peek()
    {
        if(top == -1)
        {
            System.out.println("Stack is Empty");
        }
        else
        {
            System.out.println(arr[top]+ "Peek Element");
        }
    }
    void display()
    {
        if(top == -1)
        {
            System.out.println("Stack is Empty");
        }
        else
        {
            for(int i = top; i >= 0; i--)
            {
                System.out.println(arr[i]);
            }

        }
    }
    public static void main(String[] args) 
    {
        StackUsingArray stack = new StackUsingArray();

        stack.display();

        stack.peek();

        stack.pop();


        //Push
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        //Display
        stack.display();

        //peek
        stack.peek();


        //pop
        stack.pop();

        //display after pop
        stack.display();
    }
}
