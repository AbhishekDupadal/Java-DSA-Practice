package DSA;

public class SelectionSort 
{
    public static void printArray(int[]arr)
    {
        for(int i = 0; i <arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static void selectionSort(int[] arr)
    {
        for (int i = 0; i < arr.length - 1; i++)
        {
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++)
            {
                if (arr[j] < arr[minIndex])
                {
                    minIndex = j;
                }

            }
             int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;

            //display array after every pass
            System.out.println("\nPass :"+(i+1)+":");
            printArray(arr);
        }
    }

    public static void main(String[] args)
    {
        int[] arr = {5, 1, 4, 2, 8};
        System.out.println("Before Sorting");
        printArray(arr);

        selectionSort(arr);
        System.out.println("After Sorting");
        printArray(arr);
    }
}
