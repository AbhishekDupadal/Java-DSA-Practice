//Static
public class Methods1 
{
    public static void greet()//no args, no return method
   {
    System.out.println("Hello");
   }
   
   public static void printsum(int a, int b)//Arguments , no return
   {
        int sum = a + b;
        System.out.println(sum);

   }

   public static int getNumber()
   {

    return 100;
   }
   
   public static int max(int a, int b)//args and return
   {

        if(a>b)
        {
            return a;
        }
        else
        {
            return b;
        }
   }
   
    public static void main(String[] args) 
   {
        greet();
        printsum(10,20);
       int d = getNumber();
     int c  = max(10,60);
     System.out.println(c);
     System.out.println(d);
   } 
}
