package DSA;

public class GreaterAndSmaller 
{
    public static int[] greaterAndSmaller(int[]nums)
    {
        if(nums == null || nums.length == 0)
        {
            return new int[] {0};
        }

        int count = 0;
        int index = 0;
        for(int i = 0; i<nums.length; i++)
        {
            if(nums[i]>50 && nums[i]<100)
            {
                count++;
                
            
            }
        }
         System.out.println("Count is:"+count);
            int[] result = new int[count];

            for(int i = 0; i<nums.length; i++)
            {
             if(nums[i]>50 && nums[i]<100)
            {
                result[index]=nums[i];
                index++;
             }
            }

        
        return result;
        
    }

    public static void main(String[] args) 
    {
        int numbers [] = {45, 67,75,67,80,86, 100, 52, 99, 120, 50};

        int[] arr = greaterAndSmaller(numbers);
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+",");
        }

    }
}
