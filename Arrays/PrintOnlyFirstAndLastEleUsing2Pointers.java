package DSA;

public class PrintOnlyFirstAndLastEleUsing2Pointers 
{
    void printFirstAndLast(int []nums)
    {
        int left = 0;
        int right = nums.length -1;
       
        
            System.out.println(nums[left]);
            System.out.println(nums[right]);

        
    }
    
    //Print only 2nd and last second
    void print2ndAndLastSecond(int [] nums)

    {
        int left = 1;
        int right = nums.length -2;

        System.out.println("2nd And Last 2nd ");
        System.out.println(nums[left]);
        System.out.println(nums[right]);
    }
    
    
    
    
    public static void main(String[] args) 
    {
        PrintOnlyFirstAndLastEleUsing2Pointers obj = new PrintOnlyFirstAndLastEleUsing2Pointers();

        int [] nums = {10, 20, 30, 40, 50};

        obj.printFirstAndLast(nums);

        obj.print2ndAndLastSecond(nums);

    }
}
