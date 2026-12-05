public class IntDivVsFloatDiv {
    public static void main(String[] args) {
        int a = 7;
        int b = 2;

        //integer division
        System.out.println("Integer Division:"+(a/b));

        //floating point divison
        float x = 7;
        float y = 2;

        System.out.println("Floating Division:"+(x/y));

        double p = 7;
        double q = 2;

        System.out.println("Double Division:"+(p/q));

        //Type cast and division
        System.out.println("float div int :"+((float)(a)/b));
        System.out.println("float div int :"+(a/(float)b));
        System.out.println("float div int :"+((double)(a)/b));
        System.out.println("float div int :"+(a/(double)b));

        System.out.println(7/2);
        System.out.println(7.0/2);
        System.out.println(7/2.0);

    }
}
