package DSA;

public class Rec 
{
   /*   public static void fun(int n)
    {
        if(n>0)
        {
             fun(n-1);
        System.out.println(n);
       
        }
    }*/

    static int count = 0;
    public static void countCalls(int n)
    {
        count++;
        {
            if(n == 0)
            {
                return;
            }
            countCalls(n-1);
        }
    }

    //factorial

    public static int factorial(int n)
    {
        if(n==1)
        {
            return 1;
        }

        return n * factorial(n-1);
    }


    public static void main(String[] args) 
    {
        countCalls(5);
        System.out.println("Count is :"+count);

        System.out.print("Factorial of :");
        System.out.print(factorial(5));
    }
}
