package DSA.DailyPractice;

public class ForwardTracking 
{
    public static void countOfZeros(int [] nums)
    {
        int count = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] == 0)
            {
                count ++;
            }
        }
        System.out.println("CountOfZeros :"+count);
    
    }

    static void maxInArray(int [] nums)
    {
        int max = nums[0];
        for(int i = 1; i < nums.length; i ++)
        {
            if(nums[i]>max)
            {
                max = nums[i];
            }
        }
        System.out.println("Max In Array :"+max);
    }

    static void minInArray(int [] nums)
    {
        int min = nums[0];
        for(int i = 1; i < nums.length; i ++)
        {
            if(nums[i]<min)
            {
                min = nums[i];
            }
        }
        System.out.println("Min Value In Array :"+min);
    }

    static void negativeCount(int [] nums)
    {
        int count = 0;
        for(int  i = 0; i < nums.length; i++)
        {
            if(nums[i]<0)
            {
                count++;
            }
        }
        System.out.println("Count of negative numbers is :"+count);
    }

    public static void main(String[] args) 
    {
        int [] nums = {10, 20, 0, 6, 0, 31, 0, 26, -1, -10, -20};

        countOfZeros(nums);

        maxInArray(nums);

        minInArray(nums);

        negativeCount(nums);
    }


}
