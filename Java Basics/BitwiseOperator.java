public class BitwiseOperator 
{
    public static void main(String[] args) 
    {
        int x = 10;
        int y = 6;

        System.out.println("AND: "+(x & y));
        System.out.println("OR: "+(x | y));
        System.out.println("XOR: "+(x ^ y));
        System.out.println(~x);
        System.out.println(~y);

        //shifting
        System.out.println("Shifting");
        System.out.println("Left Shift By 1 :"+(x << 1));
        System.out.println("Left Shift By 2 :"+(x << 2));
        System.out.println("Right Shift By 1:"+(x >> 1));
        System.out.println("Right Shift By 2:"+(x >> 2));

        //unsighned right shift
        System.out.println("Unsigned Right Shift");
        int z = -10;

        byte b = -10;

        System.out.println("Signed Right Shift By 1 :"+(z >> 1));
        System.out.println("Unsigned Shift BY 1 :"+(z >>> 1));

        System.out.println("Unsigned right shift by 1 :"+(byte)(b >>> 1));
        System.out.println("Unsigned right shift by 1 :"+(b >>> 1));
    }
}
