//Different Arguments
public class MethodOverloading 
{
   public static void show()
   {
    System.out.println("Hi");
   }
   
   public static void show(int a)
   {
    System.out.println("One Integer");
   }

    public static void show(int a, int b)
    {
        System.out.println("Two Integer");
    }

    //different data types

    public static void display(int a)
    {
        System.out.println("int");
    }

    public static void display(double a)
    {
        System.out.println("double");
    }

    public static void display(float a)
    {
        System.out.println("float");
    }

    public static void display(char a)
    {
        System.out.println("char");
    }

    public static void display(String a)
    {
        System.out.println("string");
    }

    // different parameters

    public static void print(int a, double b)
    {
        System.out.println("int, double");
    }

    public static void print(double a, int b)
    {
        System.out.println(" double, int");
    }

    //Exact match gets first priority

    public static void exact(int a)
    {
        System.out.println("Int");
    }
   

    public static void exact(long a)
    {
        System.out.println("long");
    }

    //return type change
    public static int add1(int a, int b)
    {
        return a +  b;
    }

    public static double add2(int a, int b)
    {
        return a + b;
    }

    //character promotion

    public static void show1(int a)
    {
        System.out.println("Int");
    }

    public static void show1(char a)
    {
        System.out.println("Char");
    }

    //parameter names doesnt matter
    public static void display1(int a)
    {
        System.out.println("Int");
    }



   public static void main(String[] args) 
    {
       show();//no arguments
       show(10);//single arguments
       show(10,20); //two arguments
       //show(10,20,30); error

       display(12);
       display(20.5);
       display(20.6);
       display('A');
       display("JAVA");

       print(15,17.0);
       print(17.2, 18);


    }
}
