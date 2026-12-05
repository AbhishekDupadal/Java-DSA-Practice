public class Loops 
{
    public static void main(String[] args) 
    {
       /*  for(int i = 1; i <= 5; i++)
        {
            System.out.println(i);
        }
            //do while
            int i = 1;
            while(i<=5)
            {
                System.out.println(i);
                i++;
            }

            //do while
            int j = 1;
            do{
                System.out.println(j);
                j++;
            }
            while(j<=5);*/

            //for each
            int[] numbers = {10, 20, 30, 40, 50};

            for(int pickNumber : numbers)
            {
                System.out.println(pickNumber);
            }
    }   
}
