import java.util.*;
public class EvenOddInst2 
{
    public boolean evenOddInst2(int number)
    {
        if(number % 2 == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int number = sc.nextInt();

        EvenOddInst2 obj = new EvenOddInst2();

        boolean result = obj.evenOddInst2(number);

        if(result)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
    }
}
