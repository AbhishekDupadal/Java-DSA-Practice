package DSA;

public class QuickSort 
{
    public static void quickSort(int [] arr, int low, int high)
    {
         if (low >= high)
        {
            return;
        }
        int pivot = arr[low];
        int i = low;
        int j = high;

        while(i<j)
        {
            while(i<=high && arr[i]<=pivot)
            {
                i++;
            }
            while(j>=low && arr[j]>pivot)
            {
                j--;
            }
            if(i<j)
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }  
        int temp =arr[low];
        arr[low] = arr[j];
        arr[j] = temp;     
        
        quickSort(arr, low,j - 1);
        quickSort(arr, j + 1, high);
    }  
    
public static void main(String[] args) 
{
    int [] nums = {30, 20, 45, 35, 50};

    quickSort(nums, 0, nums.length-1);

    for(int i = 0; i < nums.length; i++)
        System.out.println("Sorted Array Is :"+nums[i]);

 }


}
