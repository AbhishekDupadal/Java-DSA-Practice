package DSA;

import java.util.*;

public class ArrayAssignment 
{
    public static int getCoundOfPalindrom(int [] arr)
    {
        int count  = 0;

        for(int i =0; i <arr.length; i++)
        {
            int num = arr[i];
            int original = num;
            int reverse = 0;

            while(num > 0)
            {
                int rem = num%10;
                reverse = reverse*10+rem;
                num = num/10;
            }
            if(original==reverse)
            {
                count++;
            }
        }
        return count;
    }

    public static int [] getSumOfDigits(int [] arr)
    {
        int [] result = new int[arr.length];
        for(int i = 0; i < arr.length; i ++)
           {
            int num = arr[i];
            int sum = 0;

            while(num>0)
            {
                int rem = num%10;
                sum = sum+rem;
                num = num/10;
            }
            result[i] = sum;
        }
        
        return result;
            
    }
    public static int[] getMultipleOfDigit(int[]arr)
    {
        int [] result = new int[arr.length];
        for(int i = 0; i < arr.length;  i++)
        {
            int num = arr[i];
            int mul = 1;

            while(num>0)
            {
                int rem = num%10;
                mul = mul*rem;
                num = num/10;
            }
            result[i] = mul;
        }
        return result;
    }
    

    public static int getCountOfSignChanges(int[] arr)
    {
        int count = 0;

        for(int  i = 1; i < arr.length; i++)
        {
            if((arr[i]<0 && arr[i-1]>0 || arr[i]>0 && arr[i-1]<0))
            {
                count++;
            }
        }
        return count;
    }
    
    public static int cricketMAxScore(int[]arr)
    {
        int MaxScore = arr[0];
        int OverNumber = 1;

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i]>MaxScore)
            {
                MaxScore = arr[i];
                 OverNumber = i+1;
            }
        }
        return OverNumber;
    }
    
    public static int marksScored(int[]num1, int[]num2)
    {
        int count = 0;
        for(int i = 0; i < num1.length; i++)
        {
           
                if(num1[i]>num2[i])
                {
                    count++;
                }
            
        }
        return count;
    }

    public static int[] biggerNumber(int[]num1, int[]num2)
    {
        int[] arr = new int[num1.length];
        for(int i = 0; i < num1.length; i++)
        {
            if(num1[i]>num2[i])
            {
                arr[i]= num1[i];
            }
            else
            {
                arr[i]= num2[i];
            }
        }
        return arr;
    }
    
    public static int [] eleComparision(int[]arr1, int[]arr2)
    {   int index = 0;
        int [] arr = new int[arr1.length];
        for(int i = 0; i < arr1.length; i++)
        {
            boolean isDuplicate = false;

            for(int j = 0; j<arr2.length; j++){
                if(arr1[i]==arr2[j]){
                    isDuplicate = true;
                    break;
                }

            }
            if(!isDuplicate){
                arr[index]=arr1[i];
                index++;
            }
        }
           
        return arr;

    }
    
    
    public static void main(String [] args)
    {
        //int [] nums = {121, 45, 7, 1331, 80};
        //int result = getCoundOfPalindrom(nums);
        //System.out.println("count "+result);

        //int [] nums ={123, 45, 9};
        //int [] result = getSumOfDigits(nums);
        //System.out.println(Arrays.toString(result));
      
        //int [] arr ={123, 45, 6, 32};
        //int [] result = getMultipleOfDigit(arr);
        //System.out.println(Arrays.toString(result));
    

       // int [] nums = {3, -2, -5, 4, 6, -1};
       // int result = getCountOfSignChanges(nums);
       // System.out.println(result);

       // int [] runs = {6, 12, 4, 15, 9};
        //int result = cricketMAxScore(runs);
        //System.out.println(result);

        //int[]num1 = {78, 65, 90, 55, 82};
        //int[]num2 = {70, 80, 85, 60, 82};
        //int result = marksScored(num1,num2);
        //System.out.println(result);
    
        //int[]num1 = {4, 9, 2, 7};
        ///int[]num2 = {6, 3, 8, 7};
        ///int [] result = biggerNumber(num1,num2);
        
        //System.out.println(Arrays.toString(result));

        int []num1 = {1, 4, 6, 8, 10};
        int []num2 = {4, 8, 12};
        int [] result = eleComparision(num1, num2);

        System.out.println(Arrays.toString(result));
        
    
    }
}
