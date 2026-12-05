
package DSA.LinkedList;

public class SinglyLinkedList 
{
    private Node head;
    private int count;

    public SinglyLinkedList()
    {
        this.head = null;
        this.count = 0;
    }

    public void printAllNodes()
    {
        System.out.println();
        System.out.print("head -> ");

        // 1 - list is empty
        if(this.head == null)
        {
            System.out.print("null");
            return;
        }
        else
        {
            Node walker = this.head;

            while(walker != null)
            {
                System.out.print(walker.data+"-->");
                walker = walker.next;
            }

            System.out.print("null");
        }


    }

    void insertAtStart(int value)
    {
        Node newNode = new Node(value);

        //#1  - When list is empty
        if(this.head == null)
        {
            this.head = newNode;

        }
        else // #2 & 3  -  When list has one or more
        {
            newNode.next = this.head;
            this.head = newNode;
        }

        this.count++;
    }

    //Insert At End
    void insertAtEnd(int value)
    {
        Node newNode = new Node(value);

        // #1 when list is empty
        if(this.head == null)
        {
            this.head = newNode;

        }
        else
        {
            Node currentNode = this.head;

            while(currentNode.next != null)
            {
                currentNode = currentNode.next;
            }

            currentNode.next = newNode;
        }

        this.count++;
    }

    //Insert At Any Position

    void insertAtPosition(int value, int position)
    {
        if(position < 1 || position > this.count+1)
        {
            System.out.println("Invalid Position");
            return;

        }

        if(position == 1)
        {
            this.insertAtStart(value);
            return ;

        }

        if(position == this.count+1)
        {
            this.insertAtEnd(value);
            return;
        }

        Node currentNode = this.head;
        int count = 1;

        //step 1 -- create a new node
        Node newNode = new Node(value);

        //step 2 -- take the currentNode to position -1 node
        while(count < position-1)
        {
            currentNode = currentNode.next;
            count++;
        }

        //step 3 --
        newNode.next = currentNode.next;

        //step 4 --
        currentNode.next = newNode;

        //step 5 --
        this.count++;
    }

    boolean searchNode(int key)
    {
        boolean isfound = false;

        Node currentNode = head;
        while (currentNode.next != null) 
        {
            if(currentNode.data == key)
            {
                System.out.println("Key is found");
                isfound = true;
            }
            else
            {
                System.out.println("Key is not found");
            }
            currentNode = currentNode.next;
        }
        
        return isfound;
    }

    //delete at start
    void deleteAtStart()
    {
        //List is Empty
        if(this.head == null)
            return ;

        //single and multiple
        this.head = this.head.next;
        this.count--;
    }

    //delete at end
    void deleteAtEnd()
    {
        if(this.head == null)
            return ;

        //List has only one node
        if(this.head.next == null)
        {
            this.head = null;
            return ;
        }

        //List has many nodes  - go to the last but one node
        Node walker = this.head;
        while(walker.next.next != null)
        {
            walker = walker.next;
        }
        walker.next = null;
        this.count--;
    }

    void deleteAtPosition(int Position)
    {
        if(Position < 1 || Position > this.count)
        {
            System.out.println("Invalid Position");
            return ; 
        }

        if(Position == 1)
        {
            this.deleteAtEnd();
            return ;

        }
        if(Position == this.count)
        {
            this.deleteAtEnd();
            return ;
        }

        Node walker = this.head;
        count = 1;
        while (count < Position-1) 
        {
            walker = walker.next;
        }
        walker.next = walker.next.next;
        this.count--;
    }

    void creatLoop()
     {
        if(this.head == null)
        {
            return;
        }
        Node currentNode = this.head;
        while(currentNode.next != null)
        {
            currentNode = currentNode.next;
        }
    currentNode.next = this.head;
}
boolean isItLoop() {

    if (head == null) {
        return false;
    }
    if(head.next == head)
    {
        return false;
    }
    if(head.next == head)
    {
        return true;
    }

    Node slow = head;
    Node fast = head;

    while (fast != null && fast.next != null) {

        slow = slow.next;
        fast = fast.next.next;

        if (slow == fast) {
            return true;
        }
    }

    return false;
}

    int getMiddleNodeValue()
    {
        if(head == null)
        {
            return -1;
        }
        if(head.next == null)
        {
            return head.data;


        }
        Node fast = head;
        Node slow = head;

        while(fast != null && fast.next != null)
        {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow.data;
    }

}
