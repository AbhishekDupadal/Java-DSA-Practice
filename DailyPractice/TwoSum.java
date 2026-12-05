package DSA.DailyPractice;
public class TwoSum {
    public static void getTwoSum(int [] arr, int target)
    {
        boolean isSum = false;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = i+1; j < arr.length; j++)
            {
                if(arr[i]+arr[j]==target)
                {
                    isSum=true;
                    System.out.println(arr[i]+","+arr[j]);
                      break;
                    
                }
                
            }
            break;
        }
        if(!isSum)
        {
            System.out.println("None");
        }
    }
    public static void main(String[] args) 
    {
        int [] arr = {1, 23, 16, 11, 58, 32, 79, 5, 7};
        getTwoSum(arr,59);
    }
}
