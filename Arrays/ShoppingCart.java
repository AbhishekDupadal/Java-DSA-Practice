package DSA;

public class ShoppingCart 
{
    public static int amountToPay(int[]prices)
    {
        int sum = 0;
        for(int i = 0; i < prices.length; i++)
        {
            sum = sum + prices[i];
        }

        if(sum>1000)
        {
            sum = sum - (sum*10/100);
        }


        return sum;
    }







    public static void main(String[] args) 
    {
        int prices[] = {400, 350, 450};
        int result = amountToPay(prices);
        System.out.println(result);
    }
}
