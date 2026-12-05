package DSA.DailyPractice;

import java.util.Arrays;

public class ReplaceGreatestToRight 
{
    public static int[] replaceElements(int[] arr) 
    {
        for(int i = 0; i < arr.length; i++)
        {
            int maximum = 0;
            for(int j = i + 1; j < arr.length; j++)
            {
                if(arr[j]>maximum)
                {
                    maximum = arr[j];
                }
                
            }
            arr[i] = maximum;
        }
        return arr;
    }
    public static void main(String[] args) 
    {
        int [] arr = {17, 18, 6, 4, 7, 1};
       int[] result = replaceElements(arr);
       System.out.println(Arrays.toString(result));
       
    }
}
