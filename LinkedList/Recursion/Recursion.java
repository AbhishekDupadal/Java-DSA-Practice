package DSA.LinkedList.Recursion;

import java.util.Arrays;

public class Recursion 
{
    public static void main(String[] args) 
    {
        //int count = 5;
       // recursivePrint(count);
       // int result = fibNumber(6);
        //System.out.println(result);

        //steps
        int size = 6;
        long[] memo = new long[size+1];


        Arrays.fill(memo, -1);

        long result1 = stepWays(5,memo);
        System.out.println(result1);
    }

    public static void recursivePrint(int count)
    {
        if(count == 0)
        {
            return;
        }
        System.out.println("Recursion count = "+count);
        recursivePrint(count-1);
        System.out.println("Recursion count = "+count);
         recursivePrint(count-1);
    }

    //Fib
    public static int fibNumber(int n)
    {
        if(n <= 1)
        {
            return n;
        }
        int onePrev = fibNumber(n-1);
        int twoPrev = fibNumber(n-2);
        int sum =onePrev+twoPrev;

        //System.out.println("Prev");
        return sum;
    }

    //WaysOfStairs
    public static long stepWays(int n, long[] memo)
    {
        if(n <= 1)
        {
            return n;
        }
        if (memo[n] != -1) 
            {
                 return memo[n];                
           }

        long oneStep = stepWays(n-1,memo);
        long twoStep = stepWays(n-2,memo);
        long result = oneStep + twoStep;

        //System.out.println();
        memo[n] = result;
        return result;
    }
}
