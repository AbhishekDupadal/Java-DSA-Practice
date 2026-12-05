import java.util.*;
public class SumOfEven 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number :");
        int n = sc.nextInt();

        int sum = 0;

        for(int i = 2; i <= n; i+=2)
        {
            sum = sum+i;
            
        }
        System.out.println("The sum even number :"+sum);
        sc.close();
    }
}

