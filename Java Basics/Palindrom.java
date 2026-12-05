import java.util.*;
public class Palindrom 
{
    public void Palindrom(int n)
    {
        int original = n;
        int reverse = 0;

        while(n>0)
        {
            int digit = n%10;
            reverse = reverse*10+digit;
            n = n/10;
        }
        if(original == reverse)
        {
            System.out.println("Palindrom Number");
        }
        else
        {
            System.out.println("Not a palindrom number");
        }
    }
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number :");
        int number = sc.nextInt();

        Palindrom obj = new Palindrom();
        obj.Palindrom(number);

        sc.close();

    }
}
