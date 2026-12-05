package DSA;

public class Temperature 
{
    public static int hotterDays(int []temp)
    {
        if(temp == null || temp.length == 0)
        {
            return 0;
        }
        int count = 0;
        for(int i = 1; i<temp.length; i++)
        {
            if(temp[i]>temp[i-1])
            {
                count++;
            }
        }
        return count;
    }




    public static void main(String[] args) 
    {
        //int [] temperatures = {30, 32, 31, 35, 36, 34, 37};
        //int [] temperatures = null;
        //int [] temperatures = {};
        //int [] temperatures = {0};
        //int [] temperatures = {30, 30, 30, 30, 30};
        int [] temperatures = {0 , 0, 0, 0 , 0};
        int result = hotterDays(temperatures);
        System.out.println(result);
    }
}
