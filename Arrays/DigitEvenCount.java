package DSA;

public class DigitEvenCount 
{
    public void digitEvenCount(int []arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            int count = 0;
            int num = arr[i];
            while(num>0)
            {
                int digit = num%10;
                if(digit%2==0)
                {
                    count++;
                }
                num = num/10;
            }
            if(count % 2 == 0)
            {
                System.out.println("Number of even digits in "+arr[i]+" is: "+count);
            }
        }
    }
    public static void main(String[] args) 
    {
        DigitEvenCount obj = new DigitEvenCount();
        int [] arr = {10,1,235,1435,231,2341};

        obj.digitEvenCount(arr);
    }
}
