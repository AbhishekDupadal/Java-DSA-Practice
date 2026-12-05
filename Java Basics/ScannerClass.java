import java.util.*;
public class ScannerClass 
{
   public static void main(String[] args) 
   {
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Enter First Number:");//"25"
        a = sc.nextInt(); //25 -- integer

        System.out.println("Enter Second Number:");
        b = sc.nextInt();

        c = a+b;

        System.out.println("Sum:"+c);
        sc.close();

   } 
}
