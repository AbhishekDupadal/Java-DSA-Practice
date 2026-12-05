package DSA.LinkedList.Recursion;

import java.util.Arrays;

public class Memoization 
{
    private static long fibMemoHelper(int n, long[] memo) 
    {
    if (n <= 1) {
        return n;
    }
    if (memo[n] != -1) {
        return memo[n];                 // solved before: reuse
    }
    long previous = fibMemoHelper(n - 1, memo);
    long beforePrevious = fibMemoHelper(n - 2, memo);
    long result = previous + beforePrevious;
    memo[n] = result;                   // save before returning
    return result;
  }
  public static void main(String[] args) 
  {
    int size = 6;
    long [] memo = new long[size+1];

    Arrays.fill(memo, -1);

    long result1 = fibMemoHelper(6,memo);
    System.out.println(result1);
  }

}
