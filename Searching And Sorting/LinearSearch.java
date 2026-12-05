package DSA;

public class LinearSearch 
{
    public void linearSearch(int [] arr, int key)
    {
 

    for(int i = 0; i <arr.length; i++)
    {
        if(key==arr[i])
        {
            System.out.println("Found at "+i);

            break;
        }
        
    }

    /*public static void linearSearch(int [] arr, int key)
    {
        boolean found = false;

        for()
    }*/

}

    public static void main(String[] args) 
    {
        int [] nums = {10, 20, 30, 40, 70, 15, 25};
        LinearSearch obj = new LinearSearch();

        obj.linearSearch(nums,15);

    }
}

