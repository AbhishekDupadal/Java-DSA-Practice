public class Operators 
{
   public static void main(String[] args) 
   {
    //in java relational operator only return boolean answers
        System.out.println("Relational Operator");
        int e = 20;
        int f = 10;

        System.out.println(e > f);
        System.out.println(e < f);
        System.out.println(e >= f);
        System.out.println(e <= f);
        System.out.println(e == f);
        System.out.println(e != f);

        //Logical Operators
        System.out.println("Logical Operators");
        boolean x = true;
        boolean y = false;

        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(!x);
        System.out.println(!y);

        //compound opeartors
        System.out.println("Compound Operators");
        int h = 10;
        h += 5;

        System.out.println(h);

        h -= 3;
        System.out.println(h);

        h *= 2;
        System.out.println(h);

        h /= 6;
        System.out.println(h);

        h %= 3;
        System.out.println(h);

        //Ternary operator
        System.out.println("Ternary Opearator");

        int i =30;
        int j =40;

        //Syntax -->datatype variable_name =(Conditional check)? true : false;
        int max = (i > j)? i : j;

        System.out.println(max);
   } 
}
