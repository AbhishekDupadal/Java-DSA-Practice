package DSA;

public class Traversetech2 
{
    //Reverse Array
   /*  void printRevArray(int [] nums)//10, 20, 30, 40
    {
        for(int i = nums.length-1; i >= 0; i--)
        {
            System.out.print(nums[i]+" ");
        }
    }*/

        //Index and Values
    void printRevArray(int [] nums)//10, 20, 30, 40
    {
        for(int i = 0; i<nums.length; i++)
        {
            System.out.println("value "+ nums[i] + " Index " + i);
        }
    }

    void firstHalf(int [] nums)
    {
        //for(int i = 0; i <nums.length/2; i++)
            for(int i = 0; i <= (nums.length-1)/2; i++)
        {
            System.out.println(nums[i]+" ");
        }
    }

    // Second Half Home Work

    //Alternate
    void printAlternateFromStart(int []nums)
    {
        System.out.println("From start");
        for(int i = 0; i < nums.length; i+=2)
        {
            System.out.println(nums[i]+" ");
        }
    }
    void printAlternateFromEnd(int []nums)
    {
        System.out.println("From End");
        for(int i = nums.length-1; i>=0; i-=2)
        {
            System.out.println(nums[i]+" ");
        }
    }

    //print even index values
    void printEvenIndexValues(int [] nums)
    {
        System.out.println("Even Index");
        for(int i = 0; i < nums.length; i ++)
        {
            if(i % 2 == 0)
            {
                System.out.println(nums[i]);
            }
        }
    }

    void printOddIndexValues(int [] nums)
    {
        System.out.println("Odd Index");
        for(int i = 0; i < nums.length; i ++)
        {
            if(i % 2 != 0)
            {
                System.out.println(nums[i]);
            }
        }
    }

    void printGreaterThanGiven(int []nums, int number)
    {
        System.out.println("\n\nPrintGreater Than Given");

        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] > number)
            {
                System.out.println(nums[i]+" ");
            }
        }

    }

    // less than 40-- home work

    //between given elements

    void printBetweenGivenElements(int[]nums , int num1, int num2)
    {
        System.out.println("\n\n Print Between Elements ");

        for(int i= 0; i < nums.length; i++)
        {

        }
    }

    //Div by number
    void divByNumber(int [] nums, int number)
    {
        System.out.println("Divisible by number");
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i]%number == 0)
            {
                System.out.println(nums[i]+" ");
            }
        }
    }






    public static void main(String[] args) 
    {
        Traversetech2 obj = new Traversetech2();

        int [] nums = {10, 20, 30, 40};

        obj.printRevArray(nums);

        obj.firstHalf(nums);

        obj.printAlternateFromStart(nums);

        obj.printAlternateFromEnd(nums);

        obj.printEvenIndexValues(nums);

        obj.printOddIndexValues(nums);

        obj.printGreaterThanGiven(nums, 10);

        obj.divByNumber(nums, 20);
    }
}
