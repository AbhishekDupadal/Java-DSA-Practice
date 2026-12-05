package DSA.CircularQueue;

public class CircularQueue 
{
    //Circular using array
    //Approach:
    // 1. One Array location is left empty -- sacrifice
    //bcoz : to handle empty loacation before the first element
    // 2.  front points to the empty location before the first element
    // 3. rear points to last inserted element
    ///Empty condition :Front == rear
    /// Full  condition : (rear+1) % size
    /// Because one location 

    int size;
    int rear;
    int front;
    int [] queue;

    //constructor - creates a circular queue
    //intially front and rear are = 0;
    // queue is empty now

    public  CircularQueue(int size)
    {
        this.size = size;
        front = 0;
        rear = 0;
        queue = new int[size];
    }

    //check for if queue is full
    //queue becomes full when the next position of rear becomes equal to front

    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    //check empty
    //queue becomes empty when front points to position of rear

    public boolean isEmpty()
    {
        return front == rear;
    }

    //enqueue - insert an element
    //steps;
    // 1. check if the queue is full
    // 2. Move rear one step ahead
    // 3. queue[rear] = value

    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;

        }

        rear = (rear + 1) % size;

        queue[rear] = value;
    }

    //dequeue -- deletes element
    //Steps
    // 1. check for empty
    // 2. move front
    // 3. return deleted element
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front = (front + 1) % size;

        return queue[front];
    }

    //see what is at front -- front() / peek()
    // returns the front element without removing it.

    public int front()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[(front + 1) % size];
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }
         
        int i = (front + 1) % size;

        do
        {
            System.out.println(queue[i] + " ");

            i = (i + 1) % size;
        }
        while(i != (rear + 1) % size);

        System.out.println();
    }
}
