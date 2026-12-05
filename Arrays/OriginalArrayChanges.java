package DSA;

public class OriginalArrayChanges 
{
    static void printArray(int[]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }

    //Lets change
    static void change(int[]x)
    {
        System.out.println("Before Change");

        printArray(x);
        x[0]=999;

        System.out.println("After Change");
        printArray(x);
    }
    public static void main(String[] args) 
    {
        int [] a = {10, 20, 30};

        System.out.println("Before calling");
        printArray(a);
        change(a);
        
        
        System.out.println("After calling change");
        printArray(a);

    }


}
