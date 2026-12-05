package DSA.Queue.QueueUsingArray;

public class MainQueueArray 
{
    public static void main(String[] args) {

    QueueArray q = new QueueArray(5);

    // Enqueue elements
    q.enqueue(10);
    q.enqueue(20);
    q.enqueue(30);
    q.enqueue(40);

    // Display queue
    System.out.println("\nQueue Elements:");
    q.display();

    // First element
    System.out.println("First Element: " + q.first());

    // Last element
    System.out.println("Last Element: " + q.last());

    // Dequeue
    System.out.println("\nDeleted Element: " + q.deque());

    // Display after deletion
    System.out.println("\nQueue After Deletion:");
    q.display();

    // Check empty
    System.out.println("Is Queue Empty? " + q.IsEmpty());

    // Check full
    System.out.println("Is Queue Full? " + q.isFull());
}   
}
