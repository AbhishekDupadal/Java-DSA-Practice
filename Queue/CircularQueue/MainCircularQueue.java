package DSA.CircularQueue;

public class MainCircularQueue {

    public static void main(String[] args) {
        CircularQueue Q = new CircularQueue(7);

        System.out.println("Intially");
        Q.display();

        System.out.println("Enque");
        Q.enqueue(10);
        Q.enqueue(20);
        Q.enqueue(30);
        Q.enqueue(40);
        Q.enqueue(50);
        Q.enqueue(60);
        System.out.println("\nCurrent Queue Elements");
        Q.display();

        System.out.println("n\nfront Element : "+Q.front());
        System.out.println("\nTrying to insert 70");
        Q.enqueue(70); //full

        System.out.println("Delet: "+Q.dequeue());
        System.out.println("Delet: "+Q.dequeue());

        //Current Queue = 30 40 50 60

        System.out.println("\nQueu Elements after Deletion of 10 and 20");
        Q.display();
        System.out.println("\nTrying to insert 70 and 80");
        Q.enqueue(70);
        Q.enqueue(80);

        System.out.println("New Queu Elemts are : ");
        Q.display();;

        System.out.println("Front element : "+Q.front());
    }
    
}