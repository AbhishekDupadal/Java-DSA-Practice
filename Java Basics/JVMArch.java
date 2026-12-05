public class JVMArch {
    public static void main(String[] args) {
        int x = 15;//in stack
        int y = 25;//int stack

        int z = x + y;//in stack

        String str = new String("Sum"+z);//sum40 //heap
        System.out.println(str+z);//sum4040
    }
}
