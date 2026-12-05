package DSA;

public class AverageMarks 
{

    public static double averageMarksOfStudent(int[]marks)
    {
        int sum = 0;
        for(int mark : marks)
        {
            sum = sum+mark;
        }
        return (double) sum/marks.length;
        
    }
    public static void main(String[] args) 
    {
        int marks[] = {70,85, 90, 55};

        double result = averageMarksOfStudent(marks);

        System.out.println(result);
    }
}
