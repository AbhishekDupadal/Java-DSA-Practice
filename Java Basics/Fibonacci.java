import java.util.*;
public class Fibonacci 
{
    public static int Fib(int n)
    {
        int First = 0;
        int Second = 1;
        int c=0;
        
        for(int i = 3; i <= n; i++)
        {
            
            c = First+Second;
            First=Second;
            Second=c;
    
        
        }
        return c;
    }
    
    public static void main(String[] args) 
    {
       Scanner sc = new Scanner(System.in);
       
       System.out.println("Enter the number");
       int n = sc.nextInt();

       int result = Fib(n);
       System.out.println(result);
    }
}
