import java.util.*;
public class NumberOdDigits 
{
    public static int numberOdDigits(int n)
    {
    int count = 0;
    while(n > 0)
    {
        
        n = n/10;
        count++;

    }
    return count;
}
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number :");
        int number = sc.nextInt();

        int result = numberOdDigits(number);

        System.out.println("The number of digits :"+result);
    }
}
