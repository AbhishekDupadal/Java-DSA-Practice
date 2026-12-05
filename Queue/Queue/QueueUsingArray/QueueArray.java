package DSA.Queue.QueueUsingArray;

public class QueueArray 
{
    int size;
    int front;
    int rear;
    int [] queue;

    QueueArray(int size)
    {
        this.size = size;

        queue = new int[size];

        front = -1;
        rear = -1;
    }

    //enqueue
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue Is Full");
            return ; 

        }
        rear++;

        queue[rear] = value;

        System.out.println(value+" Inserted ");

    }

    //deque
    public int deque()
    {
        if(IsEmpty())
        {
        System.out.println("Queue is empty");
        return -1;
        }
        front++;
        return queue[front];
    }

    public boolean IsEmpty()
    {
        return front == rear;
    }
    public boolean isFull()
    {
        return rear == size-1;
    }

    //first elelment

    public int first()
    {
        if(IsEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[front+1];
    }

    //last element

    public int last()
    {
        if(IsEmpty())
        {
            System.out.println("Queue Empty");
            return -1;
        }
        return queue[rear];
    }

    public void display()
    {
        if(IsEmpty())
        {
            System.out.println("Nothing to display");

        }
        System.out.println("Front");

        for(int i = front+1; i <= rear; i++)
        {
            System.out.println(queue[i]);
            System.out.println("-------------");
        }
    }
    
}
