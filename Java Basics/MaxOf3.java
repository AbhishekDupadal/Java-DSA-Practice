import java.util.*;
public class MaxOf3 
{
    public static void MaxOf3(int a,int b,int c)

    {
        if(a>b && a>c)

            System.out.println(a);
        
           // return a;
        
        else if(b>a && b>c)

            System.out.println(b);
        
           // return b;
        
        else if(c>a && c>b)

            System.out.println(c);
        
            //return c;

        //return 1;
    }
    
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the three numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        //int result = MaxOf3(a, b, c);
        MaxOf3(a, b, c);
    
       //System.out.println(result);
    }
}
