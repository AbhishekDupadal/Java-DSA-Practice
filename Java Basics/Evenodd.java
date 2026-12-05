public class Evenodd {
    static boolean isEven(int number)
    {
        if(number % 2 == 0)
        {
            System.out.println("Number is Even="+number);
            return true;
        }
        else
        {
            System.out.println("Number is Odd="+number);
            return false;
        }
    }
    static void invoke_isEven()
    {
      isEven(10);
      isEven(16);
    }

    public static void main(String[]args)
    {
        invoke_isEven();
    }
}
