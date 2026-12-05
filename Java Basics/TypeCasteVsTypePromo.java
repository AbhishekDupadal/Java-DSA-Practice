public class TypeCasteVsTypePromo {
    public static void main(String[] args) {

        //Error demo cant put int on byte
       /* int a = 10;
        byte b = a;
        System.out.println(b);//error*/

        //int stored in int
       /*  int i = 11;
        int j = i;
        System.out.println(j);*/

        long l =1234567890123456789L;
        float f = l;
       
        System.out.println(l);
        System.out.println(f);

        double n = l;
        System.out.println(n);//more precise output
    }
}
