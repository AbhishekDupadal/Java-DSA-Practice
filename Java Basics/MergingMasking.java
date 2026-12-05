public class MergingMasking 
{
    public static void main(String[] args) 
    {
        //Merging
        System.out.println("Merging");

        int first = 5; //00000101
        int second = 10; //00001010

        int result = (first << 4 | second);
        System.out.println(result);

        //Masking

        System.out.println("Masking");

        int number = 90;

        int result1 = number & 15; 
        System.out.println(result1);

    }
}
