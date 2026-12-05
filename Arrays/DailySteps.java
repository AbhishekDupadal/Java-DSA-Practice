package DSA;

import java.util.Arrays;

public class DailySteps 
{
    public static int[] steps(int []arr)
    {
        int daysCrossed = 0;
        int best = arr[0];
        for(int i = 0; i<arr.length; i++)
        {
            if(arr[i]>10000)
                daysCrossed++;
            if(arr[i]>best)
                best = arr[i];
        }
        return new int[] {daysCrossed,best};
    }
    public static void main(String[] args) 
    {
        int arr[]={8000, 12000, 10500, 9000, 15000};
        int[] result = steps(arr);
        System.out.println(Arrays.toString(result));
    }
}
