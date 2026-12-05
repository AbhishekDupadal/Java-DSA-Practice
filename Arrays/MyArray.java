package DSA;

public class MyArray {
    public static void main(String[] args) 
   {
    //Memory Created
    ArrayInserting obj = new ArrayInserting();

    System.out.println("Initial Array");

    obj.printElements();

    obj.insertAtEnd(10);

   

    obj.insertAtEnd(20);
    obj.insertAtEnd(30);
    obj.insertAtEnd(40);
    obj.insertAtEnd(50);
    obj.printElements();


    /*System.out.println("After inserting 10 and 20 at end");

    obj.printElements();


    obj.insertAtStart(5);

    System.out.println("\nAfter Inserting 5 at the start");
    obj.printElements();

    obj.insertAtAny(2, 15);
    obj.printElements();*/

    //Delete at end
    obj.deleteAtEnd();
    System.out.println("\nAfter Deleting at end");  

    obj.printElements();

    //Delete at start
    obj.deleteAtStart();
    System.out.println("\nAfter Deleting at start");    

    obj.printElements();

    //Delete at any position
    obj.deleteAtAny(2); 
    System.out.println("\nAfter Deleting at any position");
    obj.printElements();
   } 
}
