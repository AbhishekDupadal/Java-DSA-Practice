package DSA;

public class Array 
{

    //blue print
    int array[];
    int length;
    int rightIndex;

    public void arrayInserting()
    {
        length = 5;
        array = new int[length];
        rightIndex = 0;

    }
    public void insertAtEnd(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        else
        {
            
            array[rightIndex] = value;
            rightIndex++;
        }
    }
    public void insertAtStart(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        else
        {
            //shift the elements
            for(int i = rightIndex-1; i>=0; i--)
            {
                array[i+1]=array[i];

            }
            array[0]=value;
            rightIndex++;
        }
    }
    public void insertAtAnyPosition(int position,int value)
    {
         if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        if(position<0 || position > rightIndex)
        {
            System.out.println("Invalid position");
            return ;
        }
        else
        {
            for(int i = rightIndex-1; i>=position; i--)
            {
                array[i+1]=array[i];
            }
            array[position]=value;
            rightIndex++;
        }
    }

    public void deleteAtEnd()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;
        }
        else
        {
            rightIndex--;
            array[rightIndex]=0;
        }
    }
    public void deleteAtStart()
    {
         if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;
        }
        else
        {
            for(int i = 0; i <rightIndex-1; i++)
            {
                array[i]=array[i+1];
            }
            rightIndex--;
            array[rightIndex]=0;
        }
    }
    public void deleteAtAnyPosition(int position)
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;
        }
        if(position<0 || position >= rightIndex)
        {
            System.out.println("Invalid position");
            return ;
        }
        else
        {
            for(int i = position; i < rightIndex-1;i++)
            {
                array[i]=array[i+1];
            }
            rightIndex--;
            array[rightIndex]=0;


        }
    }




    public void printElements()
    {
        System.out.println("Index\tvalue");
        for(int i = 0; i < length; i++)
        {
            System.out.println(i+"\t"+array[i]);
        }
        System.out.println("size :"+rightIndex);
        System.out.println();
    }
    public static void main(String[] args) 
   {
    //Memory Created
    Array obj = new Array();
    obj.arrayInserting();
    System.out.println("Initial Array");

    obj.printElements();

  

    obj.insertAtEnd(10);
    obj.insertAtEnd(20);
      obj.printElements();

    obj.insertAtStart(5);
      obj.printElements();

    obj.insertAtAnyPosition(1, 8);
      obj.printElements();

      obj.deleteAtEnd();
    obj.printElements();

    obj.deleteAtStart();
    obj.printElements();

    obj.deleteAtAnyPosition(1);
    obj.printElements();
 }
}