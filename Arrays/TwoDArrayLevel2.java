package DSA;

public class TwoDArrayLevel2 
{
    public static int sum(int[][]arr)
    {
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j =0; j < arr[i].length; j++)
            {
                sum+=arr[i][j];
            }
        }
        return sum;

    }

    public static int getMax(int[][]arr)
    {
        int max = arr[0][0];
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(arr[i][j]>max)
                {
                    max = arr[i][j];
                }
            }
        }
        return max;
    }

    public static int getMin(int[][]arr)
    {
        int Min = arr[0][0];
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(arr[i][j]<Min)
                {
                    Min = arr[i][j];
                }
            }
        }
        return Min;
    }

    public static int[] getEvenOddCount(int[][]arr)
    {
        int evenCount = 0;
        int oddCount = 0;

       

        for(int i = 0; i <arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(arr[i][j]%2==0)
                {
                    evenCount++;
                }
                else
                {
                    oddCount++;
                }
            }
        }
        return new int[]{evenCount,oddCount};
    }

    public static boolean isKeyPresent(int[][]arr, int key)
    {
        boolean isPresent = false;

        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(key == arr[i][j])
                {
                    isPresent = true;
                }
            }
        }
        return isPresent;
    }

    public static int sumOfMainDaigonal(int [][]arr)
    {
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j<arr[i].length; j++)
            {
                if(arr[i]==arr[j])
                {
                    sum+=arr[i][j];
                }
            }
        }
        return sum;
    }

    public static int sumOfSecondaryDaigonal(int[][]arr)
    {
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j<arr[i].length; j++)
            {
                if(i+j == arr.length-1)
                {
                    sum+=arr[i][j];
                }
            }
        }
        return sum;
    }

    public static void reverse2dArray(int [][]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            int left = 0;
            int rigtht = arr[0].length-1;
            while(left<rigtht)
            {
                int temp = arr[i][left];
                arr[i][left]= arr[i][rigtht];
                arr[i][rigtht]=temp;
                left++;
                rigtht--;
            }
        }
        for(int i = 0;  i<arr.length; i++)
        {
            for(int j = 0; j<arr[i].length;  j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println("");
        }
    }
    ///hw
    /// sum of rows

    public static void getSumOfRows(int[][]arr)
    {
        
        
        for(int i = 0; i < arr.length; i++)
       {
            int sum = 0;
        
            for(int j = 0; j < arr[i].length; j++)
            {
                sum+=arr[i][j];
          
            }
            System.out.println("Row "+i+":"+sum);
        }
        
    }

    public static void getSumOfCol(int[][] arr)
    {
    for(int j = 0; j < arr[0].length; j++)
     {
        int sum = 0;

        for(int i = 0; i < arr.length; i++)
        {
            
            sum += arr[i][j];
        }

        System.out.println("Col " + j + " : " + sum);
     }
    }

    public static void printBoundaryElements(int[][]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(i == 0 || i == arr.length - 1 ||j == 0 || j == arr[i].length - 1)
                {
                    
                    System.out.print(arr[i][j]+" ");
                }
                
            }
            System.out.println("");
        }
    }
    public static void printCornerElements(int[][]arr)
    {
        for(int i = 0; i < arr.length; i ++)
        {
            for(int j = 0; j <arr[i].length; j++)
            {
                if((i == 0 || i == arr.length - 1) &&(j == 0 || j == arr[i].length - 1))
                {
                    System.out.print("Corner Elements :");
                    System.out.print(arr[i][j]+"  ");
                }
            }
            System.out.println();
        }
    }

    //Transpose new array
    public static void transpose(int[][]arr)
    {
        int[][] result = new int[arr[0].length][arr[0].length];
        
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j <arr[i].length; j++)
            {
                result[i][j]=arr[j][i];
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    
    }
    //Transpose In place
    public static void inplace(int[][]arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j <arr[i].length; j++)
            {
                int temp = arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]= temp;

                
                System.out.print("Inplace "+arr[i][j]+" ");
            }
            System.out.println();
        }

    }



    public static void main(String[] args) 
    {
        //int [][] arr = {{3,5,9},{7,6,2},{4,8,1}};
        //int result = sum(arr);
        //System.out.print("Sum"+" ");
        //System.out.println(result);
    

        //max of array
        //int result = getMax(arr);
        //System.out.println("max "+result);

        //min of array
        //int result = getMin(arr);
        //System.out.println("Min "+result);

       // int [] result = getEvenOddCount(arr);
        //for(int i = 0; i < result.length; i++)
          //  System.out.print("Even "+result[0]+" Odd "+result[1]);

        //int key = 7;
        //boolean result = isKeyPresent(arr,key);
        //System.out.println("If Key " +key+" Is Found "+result);

        //int result = sumOfMainDaigonal(arr);
        //System.out.println("Sum Of Main Daigonal"+result);

       // int result = sumOfSecondaryDaigonal(arr);
        //System.out.println("Sum Of Secondary Daigonal "+result);

        // reverse2dArray(arr);


        // getSumOfRows(arr);
        int [][] arr = {{3,5,9},{7,6,2},{4,8,1}};
        // getSumOfCol(arr);

        // printBoundaryElements(arr);

        // printCornerElements(arr);

        // transpose(arr);

         inplace(arr);
    }
}
