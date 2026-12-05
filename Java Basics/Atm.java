import java.util.*;
public class Atm 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        int correctpin = 1234;

        System.out.println("Enter ATM Pin:");
        int pin = sc.nextInt();

        if(pin == correctpin)
        {
            System.out.println("Pin Is Correct");

            System.out.println("Enter The Amount");
            int amount = sc.nextInt();

            if(amount > 0)
            {
                System.out.println("Collect The Amount");
            }
            else
            {
                System.out.println("Invalid Amount");
            }
        }
        else
        {
            System.out.println("Incorrect Pin");
        }
        sc.close();
    }   
}
