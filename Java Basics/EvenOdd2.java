import java.util.*;
import java.util.Scanner;

public class EvenOdd2 
{
    public static int EvenOdd2(int number)
    {
        if(number % 2 == 0)
        {
            return 0;
        }
        else
        {
            return 1;
        }
    }
    
    
    
    
    
    
    
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number :");
        int number = sc.nextInt();

        int result = EvenOdd2(number);

        //int result = 0;

        //new
        if(result == 0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }


    }
}
