package DSA;

public class AverageOfArray 
{
    public static double  average(int []arr)
    {

        int sum = 0;
        for(int i = 0; i < arr.length; i ++)
        {
            sum = sum+arr[i];
            
            
        }
        double average = (double)sum/arr.length;
        return average;
    }
    
    public static void main(String[] args) 
    {
        int numbers[] = {2, 9, 4, 15};
        double result = average(numbers);
        System.out.println(result);
    }
}
