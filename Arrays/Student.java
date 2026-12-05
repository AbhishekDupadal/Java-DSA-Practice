package DSA;

public class Student 
{
    public static int studentPassed(int [] arr)
    {
        int count = 0;
        for(int i = 0; i<arr.length; i++)
        {
        if(arr[i]>=35)
        {
            count++;
        }
        }
        return count;
    }
    public static void main(String[] args) 
    {
        int [] marks = {40, 22, 35, 90, 18};

        int result = studentPassed(marks);

        System.out.println(result);


    }
}
