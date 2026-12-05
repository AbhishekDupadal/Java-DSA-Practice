package DSA.StringAndChar;

public class StringBuilderBuffer 
{
    //append() -- adds text to the end
    public static void demoAppend()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.append("Programming");

        System.out.println(sb);
    }

    //2) insert()
    public static void demoInsert()
    {
     StringBuilder sb = new StringBuilder("Jva");   

     sb.insert(1,"a");

     System.out.println(sb);
    }

    //3) delete()

    public static void demoDelete()
    {
        StringBuilder sb = new StringBuilder("Java Programming");

        sb.delete(4, 16);

        System.out.println(sb);
    }

    //4) replace()
    public static void demoReplace()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.replace(0, 4, "Python");

        System.out.println(sb);
    }

    //5) reverse()
    public static void demoReverse()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.reverse();

        System.out.println(sb);
    }

    //6) Capacity()
    public static void demoCapacity()
    {
        StringBuilder sb = new StringBuilder("Java");

        System.out.println(sb.capacity());
    }

    //7) ensureCapacity() -- explore and write code

    //8) setChatAt()

    public static void demoSetCharAt()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.setCharAt(0, 'k');

        System.out.println(sb);
    }

    //9) setLength()

    public static void demoSetLength()
    {
        StringBuilder sb = new StringBuilder("Programming");

        sb.setLength(7);

        System.out.println(sb);

    }

    //10) substring() -- explore and write code
    //11) toString() -- explore and code

    //String Buffer -- same Methods are available in StringBuffer too
    //1)Difference : Thread safe (Synchronized)

    public static void demoStringBufferMethod()
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.append("Programming");

        sb.reverse(); // reversed after appending

        //impliment all the methods
    }
    public static void main(String[] args)
    {
        demoAppend();

        demoInsert();

        demoDelete();

        demoReplace();

        demoReverse();

        demoCapacity();

        demoSetCharAt();

        demoSetLength();

        //Buffer

        demoStringBufferMethod();
    }

}
