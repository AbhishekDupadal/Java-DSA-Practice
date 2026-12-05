public class Narrowing {
    public static void main(String[] args) {
        double d = 123.75;

        int i = (int)(d); //type casting --> Narrowing

        short s = (short)(d);

        byte b = (byte)(d);

       /*  int j = 130;

        byte c = (byte)(i);
        System.out.println(j);
        System.out.println(c);*/

        System.out.println(d);
        System.out.println(i);
        System.out.println(s);
        System.out.println(b);
    }
}
