package DSA;

import java.util.Arrays;

public class EvenOddArray 
{
    public static int[] evenOdd(int []arr)
    {
        int [] result = new int[arr.length];
        {
            for(int i = 0; i<arr.length; i++)
                if(arr[i] % 2 == 0)
                    result[i]=arr[i]/2;
                else
                    result[i]=arr[i]*2;
        }
        return result;
    }
    
    public static void main(String[] args) 
    {
        int [] numbers ={4, 7, 10, 3};
        int[] result = evenOdd(numbers);
        System.out.println(Arrays.toString(result));
    }
}
