package DSA;

public class ReverseArrayUsing2Pointers 
{
    void printReverseArray(int[]nums)
    {
    int left;
    int right;

    if(nums.length % 2 == 0)
    {
        left = (nums.length / 2) -1;
        right = nums.length / 2;

    }
    else
    {
        left = nums.length /2;
        right = left;
    }
    System.out.println("Reverse Array using two pointers");
    while(left>=0 && right<nums.length)
    {
        if(left == right)
            System.out.println(nums[left]);
        else
            System.out.println(nums[left]+"---"+nums[right]);
        
        left--;
        right++;
    }
}




    public static void main(String[] args) 
    {
        ReverseArrayUsing2Pointers obj = new ReverseArrayUsing2Pointers();

        int [] nums = {10, 20, 30, 40, 50, 60};

        obj.printReverseArray(nums);
    }
}
