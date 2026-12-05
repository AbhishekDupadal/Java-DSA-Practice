import java.util.*;
public class Voting 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Age");
        int age = sc.nextInt();

        System.out.println("Are You Indian Citizen?(YES/NO");
        String nationality = sc.next();

        if(age >= 18 && nationality.equalsIgnoreCase("Yes"))
        {
            System.out.println("You are eligible to vote");
        }
        else
        {
            System.out.println("Not eligible to vote");
        }

    }
}
