package DSA;

public class getSumOfFirstAndLast 
{
    public static int getSumOfFirstAndLast(int[]arr)
    {
        int sum = 0;
        for(int i=0; i<arr.length; i++)
        {
            sum = (arr[0]+arr[arr.length-1]);
            }

                
            return sum;
    }
    
    public static void main(String[] args) 
    {
        int []nums = {7, 3, 9, 4};
        int result = getSumOfFirstAndLast(nums);
        System.out.println(result);
    }
}
