package DSA;

public class TwoDArray 
{
    public static void PrintArray(int [][]arr)
    {
        for(int i = 0; i < arr.length; i ++)
        {
            for(int j = 0; j <arr[i].length; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println("");
        }
    }

    //print matrix address
    public static void printAddressOfMatrix(int [][]arr)
    {
        System.out.println(arr);
    }
    

    //print row address
    public static void rowAddress(int[][]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println();
    }

    //print row count
    public static void printRowCount(int[][]arr)
    {
        System.out.println("count : " +arr.length);
    }

    //print col count
    public static void printColCount(int[][]arr)
    {
        System.out.println("count  :"+arr[0].length);
    }

    //print first row
    public static void printFirstRow(int[][]arr)
    {
        for(int j = 0; j < arr[0].length; j++)
        {
            System.out.print(arr[0][j]+" ");
        }
        System.out.println();
    }

    //print last row
    public static void printLastRow(int[][]arr)
    {
        for(int j = 0; j < arr[0].length; j++)
        {
            System.out.print(arr[arr.length-1][j]+" ");
        }
        System.out.println();
    }

    //print first column
    public static void printFirstCol(int[][]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i][0]+" ");
        }
        
    }

    //print last col
    public static void printLastCol(int[][]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i][arr.length-1]+" ");
        }

    }

    //Print Main Daigonal Array
    public static void printMainDaigonal(int[][]arr)
    {
        for(int i = 0; i < arr.length; i ++)
        {
            for(int j = 0; j <arr[i].length; j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.print(arr[i][j]);
                }
            }    
            System.out.println();
        }
    }

    //Secondary Daigonal
    public static void printSecondaryDigonal(int[][]arr)
    {
        for(int i = 0; i < arr.length; i ++)
        {
            for(int j = 0; j <arr[i].length; j++)
            {
                if(i+j == arr.length-1)
                {
                    System.out.println(arr[i][j]+" ");
                }
            }
        }

    }


    public static void main(String[] args) 
    {
        System.out.println("Print matrix");
        int [] [] nums = {{3, 5, 9}, {7, 6, 2},{4, 8, 1}};
        PrintArray(nums);

        System.out.println("Address");
        printAddressOfMatrix(nums);

        System.out.println("rows address");
        rowAddress(nums);

        System.out.println("Rows Count");
        printRowCount(nums);

        System.out.println("Col Count");
        printColCount(nums);

        System.out.println("print first row");
        printFirstRow(nums);

        System.out.println("print last row");
        printLastRow(nums);

        System.out.println("print First Col");
        printFirstCol(nums);

        System.out.println("print last col");
        printLastCol(nums);

        System.out.println("Main Daigonal");
        printMainDaigonal(nums);

        System.out.println("Secondary Daigonal");
        printSecondaryDigonal(nums);
    }
}
