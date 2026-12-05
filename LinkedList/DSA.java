
package DSA.LinkedList;

public class DSA {

    public static void main(String[] args) {

        SinglyLinkedList singlyList = new SinglyLinkedList();
        SinglyLinkedList luckyNumbers = new SinglyLinkedList();
        SinglyLinkedList example = new SinglyLinkedList(); 

        // Initially list is empty
        singlyList.printAllNodes();

        // Insert first node
        singlyList.insertAtStart(100);
        singlyList.printAllNodes();

        // Insert second node
        singlyList.insertAtStart(200);
        singlyList.printAllNodes();

        luckyNumbers.insertAtStart(10);
        luckyNumbers.printAllNodes();

        // Insert third node
        singlyList.insertAtStart(300);
        singlyList.printAllNodes();

        luckyNumbers.insertAtStart(20);
        luckyNumbers.printAllNodes();

        // Insert at end
        luckyNumbers.insertAtEnd(1);
        luckyNumbers.printAllNodes();

        singlyList.insertAtEnd(10);
        singlyList.printAllNodes();

        // Insert at specific position
        luckyNumbers.insertAtPosition(1, 1);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtPosition(20, 2);
        luckyNumbers.printAllNodes();

        luckyNumbers.insertAtPosition(1000, 5);
        luckyNumbers.printAllNodes();

        //luckyNumbers.searchNode(1000);

        luckyNumbers.deleteAtStart();
        luckyNumbers.printAllNodes();

        luckyNumbers.deleteAtEnd();
        luckyNumbers.printAllNodes();

        luckyNumbers.deleteAtPosition(4);
        luckyNumbers.printAllNodes();

        luckyNumbers.deleteAtPosition(1);
        luckyNumbers.printAllNodes();

        luckyNumbers.creatLoop();
        //luckyNumbers.printAllNodes();
        boolean result = luckyNumbers.isItLoop();
        System.out.println(result);


        
        example.insertAtStart(10);
        example.printAllNodes();

        example.creatLoop();
        boolean result1 = example.isItLoop();
        System.out.println();
        System.out.println(result1);

        luckyNumbers.getMiddleNodeValue();
        luckyNumbers.printAllNodes();


        
    }
}
