import java.util.*;
public class EvenOddInst 
{
   public void evenOddInst(int number)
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

        System.out.println("Enter a Number");
        int number = sc.nextInt();

        EvenOddInst obj = new EvenOddInst();

        obj.evenOddInst(number);

        sc.close();
    }
}
