package DSA.DailyPractice;

public class Zeros 
{
    public static int[] removeZeros(int [] arr)
    {
        if( arr == null || arr.length == 0)
        {
            return new int[] {0};
        }
        int index = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] != 0)
            {
                arr[index] = arr[i];
                index++;
            }
        }
        for(int i = index; i < arr.length; i++)
        {
            arr[index] = 0;
            index++;

        }
        return arr;
    }
    public static void main(String[] args) 
    {
        int [] arr = {0,0,1,2,3};
       // int [] arr = {};
        //int [] arr = {1,2,0,3,0};
        //int [] arr = {0,0,0,0,0};
        //int [] arr = {-1,-2,0,-4};
        //int [] arr = {-1,-2,-3,-4};
        int [] result = removeZeros(arr);
        for(int i = 0; i < result.length; i++)
        {
            System.out.println(result[i]);
        }
    }
}
