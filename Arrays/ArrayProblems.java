
package DSA;

public class ArrayProblems 
{
    public static int getSumOfNumberEndingWithDigit(int[] arr, int digit)
    {
        if (arr == null || arr.length == 0)
        {
            return 0;
        }

        int sum = 0;
        int num = 0;

        for (int i = 0; i < arr.length; i++)
        {
            num = arr[i] % 10;

            if (num == digit)
            {
                sum += arr[i];
            }
        }

        return sum;
    }

    public static void main(String[] args) 
    {
        int[] nums = {10, 14, 28, 34, 90, 64};
        //int[] nums = {0};
       // int [] nums = {};

        int result = getSumOfNumberEndingWithDigit(nums, 4);

        System.out.println(result);


        
    }
}
