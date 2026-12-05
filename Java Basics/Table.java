public class Table 
{
    public static void main(String[] args) 
    {
       /*  for(int i = 2; i <= 10; i++)
        {
            for(int j = 1; j <= 10; j++)
            {
                System.out.println(i + " X " + j + " = " + i * j);
            }
            System.out.println("");
        }*/

          /*   for(int i = 1; i <= 5; i++)
            {
                for(int j = 1; j <= 5; j++)
                {
                    System.out.print("    *    ");
                }
                System.out.println("");
            }*/


        //Left Triangle

        /*for(int i = 5; i >=1 ; i--)
        {
            for(int j = 1; j<=i; j++)
            {
                System.out.print(" Abhi ");
            }
            System.out.println("");
        }*/

        //right Triangle

        for(int i =1; i <= 5; i++)
        {
            for(int j = 1; j <= 5 - i; j++)
            {
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
