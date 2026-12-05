package DSA;

import java.util.Arrays;

public class InsertionSort 
{
    public static void insertionSort(int []arr)
    {
        for(int i = 1; i <arr.length; i++)
        {
            int key = arr[i];
            
            int j = i - 1;
            while (j >= 0 && arr[j] > key) 
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    System.out.println(Arrays.toString(arr));
    }

    public static void main(String[]args)
    {
        int [] arr ={7 ,3 , 8 , 2, 6};
        System.out.println("Before sorting "+ Arrays.toString(arr));
        System.out.println();
        System.out.print("After Sorting ");
        insertionSort(arr);
       // System.out.println("After Sorting "+Arrays.toString(arr));
    }
}
