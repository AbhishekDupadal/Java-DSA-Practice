public class NestedIfElse 
{
    public static void main(String[] args) 
    {
        int age = 20;
        int height = 175;
        boolean medicalFit = true;
        
        if(age >=18)
        {
            if(height >= 175)
            {
                if(medicalFit)
                {
                    System.out.println("Selected");
                }
                else
                {
                    System.out.println("Not Fit");
                }   
        
            }
         else
            {
                System.out.println("not height");
            }   
        }
        else {
            System.out.println("Not Aged matched");
        }
    }    
}
