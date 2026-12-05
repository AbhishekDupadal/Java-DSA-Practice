public class NestedIfForJava 
{
    public static void main(String[] args) 
    {
        int age = 20;
        int height = 175;
        boolean medicalFit = true;
        boolean physicalPassed = true;

        if(age >=18)
        {
            if(height >= 175)
            {
                if(medicalFit)
                {
                    if(physicalPassed)
                    {
                        System.out.println("Selected");
                    }
                }
            }
        }
    }
}
