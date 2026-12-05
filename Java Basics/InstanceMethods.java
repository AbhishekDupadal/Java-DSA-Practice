//Static
public class InstanceMethods 
{
    public  void greet()//no args, no return method
   {
    System.out.println("Hello");
   }
   
   public  void printsum(int a, int b)//Arguments , no return
   {
        int sum = a + b;
        System.out.println(sum);

   }

   public  int getNumber()
   {

    return 100;
   }
   
   public  int max(int a, int b)//args and return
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
        //single object for all the methods

        InstanceMethods obj = new InstanceMethods();

       obj.greet();
        obj.printsum(10,20);
       int d = obj.getNumber();
     int c  = obj.max(10,60);
     System.out.println(c);
     System.out.println(d);
   } 
}
