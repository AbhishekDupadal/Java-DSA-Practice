package DSA;

public class NoOfOddEven 
{
    public int[] noOfOddEven (int [] arr)
    {
        int even = 0;
        int odd = 0;
        
        for(int num : arr)
        {
            if(num % 2 == 0)
              {
                even++;
              }
            else
               {
                odd++;
               }

            }
        return new int[] {even,odd};
               
    }
    
    
    
    
    public static void main(String[] args) 
    {
        NoOfOddEven obj = new NoOfOddEven();
        int [] arr = {3 , 8 , 5 , 12, 7, 10, 11, 12, 13};

        int[] result = obj.noOfOddEven(arr);

        System.out.println("["+result[0]+","+result[1]+"]");
    }
}
