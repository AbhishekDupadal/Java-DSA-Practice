
//Static
public class OneObjectForOneMethod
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

        InstanceMethods obj1 = new InstanceMethods();
        obj1.greet();

        InstanceMethods obj2 = new InstanceMethods();
        obj2.printsum(10,20);

        InstanceMethods obj3 = new InstanceMethods();
       int d = obj3.getNumber();

       InstanceMethods obj4 = new InstanceMethods();
        int c  = obj4.max(10,60);
       System.out.println(c);
       System.out.println(d);
   } 
}
