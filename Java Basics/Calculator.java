import java.util.*;
public class Calculator 
{
    public static void main(String[] args) 

    {
        Scanner sc = new Scanner(System.in);

        System.out.println("=========Calculator===========");
        System.out.println("1 . Addition");
        System.out.println("2 . Substraction");
        System.out.println("3 . Multiplication");
        System.out.println("4 . Division");   

        System.out.println("Enter Your Choice");
        int choice = sc.nextInt();

        System.out.println("Enter Your First Number");
        int a = sc.nextInt();

        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();

        switch(choice){
            case 1:
                System.out.println("Result : "+(a+b));
                break;

            case 2:
                System.out.println("Result : "+(a-b));
                break;

            case 3:
                System.out.println("Result : "+(a*b));
                break;

            case 4:
                System.out.println("Result : "+(a/b));
                break;

            default:
                System.out.println("Invalid Choice");
                
        }
    }    
}
