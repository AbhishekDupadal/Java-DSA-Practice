package DSA;

public class DiffOfLarAndSmall 
{
    public static int difference(int []arr)
    {
        int largest = arr[0];
        int smallest = arr[0];
        for(int i = 0; i<arr.length; i++)
        {
            if(arr[i]>largest )
            {
                largest = arr[i];
            }
            if(arr[i]<smallest)
            {
                smallest = arr[i];
            }

        }
        int result = largest - smallest;

        return result;
    }
     public static void main(String[] args) 
    {
       int [] numbers =  {14, 3, 27, 9};

       int result = difference(numbers);

        System.out.println(result);
    }
}
