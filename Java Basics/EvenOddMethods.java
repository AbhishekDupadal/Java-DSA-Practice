import java.util.*;
public class EvenOddMethods //static + void
{
    public static void evenodd1(int number)
    {
        if(number % 2 == 0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
    }
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number :");
        int number = sc.nextInt();

        evenodd1(number);

        sc.close();

    }
}
