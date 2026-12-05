import java.util.*;

public class NestedIfElseIf 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Age");
        int age = sc.nextInt();

        System.out.println("Enter Percentage");
        int percentage = sc.nextInt();

        if(age >= 18)
        {
            if(percentage >= 90)
            {
                System.out.println("Officer");

            }
            else if(percentage >= 75)
            {
                System.out.println("Technical");
            }
        
        else if(percentage >= 60)
        {
            System.out.println("GD");
        }
    }
        else
    {
        System.out.println("Not Qualified");
    }
    sc.close();
    }
    
}
