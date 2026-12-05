import java.util.*;
public class Skip 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter The Limit");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++)
            {
            if(i % 3 == 0)
            {
                continue;
            }
            System.out.println(i);
        }
            sc.close();
    }
}
