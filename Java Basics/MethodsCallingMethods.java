public class MethodsCallingMethods 
{
    public static void greet()
    {
        System.out.println("Hello");
    }

    public static void  welcome()
    {
        System.out.println("Welcome");

        greet();

        System.out.println("Welcome method ends");
    }

     public static void main(String[]args)
    {
        System.out.println("Main starts");
        welcome();

        System.out.println("Main ends");
    }
}
