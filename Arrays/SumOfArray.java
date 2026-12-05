package DSA;

public class SumOfArray 
{
    public static int sumOfIndex(int []arr)
    {
        int sum = 0;
        for(int i = 0; i<arr.length-1; i++ )
        {
         sum = sum+arr[i+1];
        }
        return sum;
    }



    public static void main(String[] args) 
    {
        int [] num ={10, 3, 20, 7, 30};
       int result =  sumOfIndex(num);
       System.out.println(result);
    }
}
