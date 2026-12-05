import java.util.*;
public class CombineConditions 
{
    public static void main(String[] args) 
    {
       Scanner sc = new Scanner(System.in);
       
       System.out.println("Enter Age");
       int age = sc.nextInt();

       System.out.println("Enter the Height");
       int height = sc.nextInt();

       System.out.println("Enter Percentage");
       double percentage = sc.nextDouble();

       System.out.println("Are u medically fit");
       boolean medicalFit = sc.nextBoolean();

       System.out.println("\n=================AND(&&)=============");
       //all conditions must be true
        if(age >= 18 && height >= 170 && medicalFit)
        {
            System.out.println("Eligible For Army");
        }
        else
        {
            System.out.println("Not Eligible For Army");
        }

        System.out.println("\n==============OR(||)=============");
        System.out.println("|| --> Atleast one condition is true");

         if(percentage >=90 || medicalFit){
            System.out.println("Special Consideration");

        }
        else {
            System.out.println("Not Eligible");
        }

        //Reverse the Boolean
        System.out.println("Revrse Boolean");
        if(!medicalFit){
            System.out.println("Medical Test Failed");
        }
        else {
            System.out.println("Passed");
        }
        System.out.println("");

        //Combine all operators 
        System.out.println("Combine all operators");
         if((age >= 18 & height >=170) && (percentage >=60 || medicalFit)){
            System.out.println("Finale Selected");
         }
         else {
            System.out.println("not Selected");
         }
    }
}