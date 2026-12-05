package DSA.LinkedList;

public class SinglyLL {
    static class node{
        int data;
        node next;

        node(int data)
        {
            this.data = data;
            this.next = null;
        }


    }
    static node head = null;
    
    public static void insertAtStart(int data)
    {
        node newNode = new node(data);
        System.out.print("Head"+"-->");
        if(head == null)
        {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }
    public static void Display()
    {
        if(head == null)
        {
            System.out.println("Empty");
            return;
        }
        node current = head;
        while(current != null)
        {
            System.out.print(current.data+"-->");
            current=current.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        insertAtStart(100);
        Display();
        insertAtStart(200);
        Display();
        insertAtStart(300);
        Display();
    }
}
