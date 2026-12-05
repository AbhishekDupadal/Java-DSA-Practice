public class Errors {
    static int add()//instead of int ryt string
    {
        //return "Hello"Type mismatch: cannot convert from String to int
        return "Hello";
    }

    public static void main(String[] args) {
        //syntax error

        //semantic error --> logical error code is compiled and ran
        //output is not same as expected output
        //Who gives error -->JVM
        int a = 5;
        int b = 2;

        int area = 2*(a+b);//logic problem
        //Fix
        System.out.println(area);
        
        //wrong return type
        System.out.println(add());
    }
}
