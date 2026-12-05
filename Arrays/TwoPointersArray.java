package DSA;

public class TwoPointersArray 
{
    //end to center
    void printTwoPointersArray(int [] nums)
    {
    int left = 0;
    int rigtht = nums.length-1;
    while(left<=rigtht)
    {
        if(left == rigtht)
        {
            System.out.print("left "+nums[left]);
        }
        else
        {
        System.out.println("left "+nums[left]+" "+"rigtht "+nums[rigtht]);
        }
        left++;
        rigtht--;
    }
   System.out.println(" ");

}

    void startFromCenterMoveAway(int[ ] nums)
    {
        System.out.println("startFromCenterMoveAway");
        int left;
        int right;

        //even length array
        if(nums.length % 2 == 0)
        {
            left = nums.length/2 -1;  //3rd index
            right = nums.length/2;    //4th index
        }


        //odd length array
        else
        {
            left = nums.length/2;
            right = left;

        }

        while(left>=0 && right < nums.length)
        {
            if(left == right)
            {
                System.out.println(nums[left]);
            }
            else
            {
                System.out.println(nums[left]+"---"+nums[right]);
            }
            right++;
            left--;
        }
    }




    public static void main(String[] args) 
    {
        TwoPointersArray obj  = new TwoPointersArray();

        int [] nums = {1, 2, 3, 4, 5, 6, 7};

        obj.printTwoPointersArray(nums);

        obj.startFromCenterMoveAway(nums);

    }
}
