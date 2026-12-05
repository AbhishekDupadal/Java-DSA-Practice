package DSA;

public class ArrayInserting 
{
    //Blue Print
    int[]array;
    int length;
    int rightIndex;  //size of the array = number of elements in an array

    public ArrayInserting()
    {
        //Decoration
        length = 5;
        array = new int[length];
        rightIndex = 0;
    }

    //Insert at end
    public void insertAtEnd(int value)
    {
        //First Edge Case Array full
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

    //Insert at start
    public void insertAtStart(int value)
    {
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return;

        }
        else
        {
            //shift elements
            for(int i = rightIndex -1; i >= 0; i--)
            {
                array[i+1]=array[i];
            }
            //insert
            array[0]=value;
            rightIndex++;

        }
    }

    //Insert At Any Position

    public void insertAtAny(int position, int value)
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
            for(int i = rightIndex-1; i < position; i--)
            {
                array[i+1]=array[i];
            }
            array[position]=value;
            rightIndex++;

        }
    }
    //Array Deleting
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
    //Delete at start
    public void deleteAtStart()
    {
        if(rightIndex == 0)
        {
            System.out.println("Array is empty");
            return;
        }
        else
        {
            for(int i = 0; i < rightIndex-1; i++)
            {
                array[i]=array[i+1];
            }
            rightIndex--;
            array[rightIndex]=0;
        }
    }   
    //Delete at any position
    public void deleteAtAny(int position)           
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
            for(int i = position; i < rightIndex-1; i++)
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

}
