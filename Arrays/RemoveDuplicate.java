
package DSA;

public class RemoveDuplicate 
{
    public static void removeDuplicateFromArray(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            return;
        }

        int Readindex = 1;
        int Writeindex = 1;

        for (; Readindex < nums.length; Readindex++)
        {
            if (nums[Readindex] == nums[Readindex - 1])
            {
                continue;
            }
            else
            {
                nums[Writeindex] = nums[Readindex];
                Writeindex++;
            }
        }

        if(Writeindex == 0)
        {
            nums[Writeindex] = nums[0];
            Writeindex++;
        }
        while(Writeindex < nums.length)
        {
            nums[Writeindex] = 0;
            Writeindex++;
        }
        return;
    }

    public static void main(String[] args) 
    {
        int[] nums = {1, 1, 2, 3, 4, 4, 5};
        //int [] nums = {1, 1, 1, 1, 1, 1, 1};
        //int [] nums = {};
       // int [] nums = {1};

        removeDuplicateFromArray(nums);

        for (int i = 0; i < nums.length; i++)
        {
            System.out.print(nums[i]+" ");
        }
    }
}
