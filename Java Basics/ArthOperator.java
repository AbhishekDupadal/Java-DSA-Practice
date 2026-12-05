import java.util.*;
public class ArthOperator 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int a ,b;
        
        System.out.println("Enter the First Number");
        a = sc.nextInt();

        System.out.println("Enter the second Number");
        b = sc.nextInt();

        System.out.println("Addition :"+(a+b));
        System.out.println("Substraction :"+(a-b));
        System.out.println("Multiplication :"+(a*b));
        System.out.println("Division :"+(a/b));
        System.out.println("Modulus :"+(a%b));

        sc.close();

    }

    
}
