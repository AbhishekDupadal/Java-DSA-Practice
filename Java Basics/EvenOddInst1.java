import java.util.*;
public class EvenOddInst1 
{
    public int evenOddInst(int number)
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

        System.out.println("Enter a number");
        int number = sc.nextInt();

        EvenOddInst1 obj = new EvenOddInst1();

        int result = obj.evenOddInst(number);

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
