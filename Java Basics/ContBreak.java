public class ContBreak 
{
    public static void main(String[] args) 
    {
        System.out.println("===========Break()===========");
        int i;
        for(i = 1; i <= 10; i++)
        {
            if(i==6)
            break;
            System.out.println(i);
        }

        System.out.println("Loop terminated");
        System.out.println("");

        System.out.println("==========Continue()=========");

        for(int j = 1; j <= 10; j++)
        {
            if( j == 6)
            {
                continue;

            }
            System.out.println(j);
        }
    }
}
