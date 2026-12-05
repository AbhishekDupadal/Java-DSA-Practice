public class Marks
{
    public static void main(String[]args)
    {
        int sub1 = 89;
        int sub2 = 95;
        int sub3 = 78;
        int sub4 = 93;
        int sub5 = 69;
        int sub6 = 97;

        int total = sub1+sub2+sub3+sub4+sub5+sub6;

        double average = total/6.0;
        double percentage = (total/600.0)*100;

        System.out.println("Total:"+total);
        System.out.println("Average:"+average);
        System.out.println("Percentage:"+percentage+"%");
        
    }
}