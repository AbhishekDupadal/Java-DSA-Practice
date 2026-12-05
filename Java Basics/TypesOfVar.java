//How JVM behave with static, instance, and local variable
public class TypesOfVar
{
    static int b;
    int c;

    public static void main(String[]args)
    {
        //It is mandatory that assign a value inside method
        int a=5;
        System.out.println(a);

        //static demo
        System.out.println(b);

        //instance
        TypesOfVar obj=new TypesOfVar();
        System.out.println(obj.c);
    }
}