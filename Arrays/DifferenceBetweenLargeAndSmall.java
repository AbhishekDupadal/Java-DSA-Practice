package DSA;

public class DifferenceBetweenLargeAndSmall 
{
    public static int getDifferenceBetweenLargeAndSmall(int[]nums)
    {
        if(nums==null || nums.length==0)
        {
            return 0;
        }

        int large = nums[0];
        int small = nums[0];

        for(int i = 1; i<nums.length; i++)
        {
            if(nums[i]>large)
            {
                large = nums[i];
            }

            if(nums[i]<small)
            {
                small = nums[i];
            }
        }
        int difference = large-small;

        return  difference;
    } 
    
    public static void main(String[] args) 
    {
        //int [] nums = {14, 3, 27, 9};
        //int [] nums = {};
        //int [] nums = {-14, -3, -27, -9};
        //int [] nums = {45};
        //int [] nums = {5, 5, 5, 5, 5, 5};
        int [] nums = {2, 2, 25, 24, 25};
        //int [] nums = null;

        int result = getDifferenceBetweenLargeAndSmall(nums);
        System.out.println(result);
    }
}
