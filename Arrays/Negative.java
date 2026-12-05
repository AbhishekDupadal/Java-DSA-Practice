package DSA;

import java.util.Arrays;

public class Negative 
{
    public static int [] negative(int [] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i]<0)
            {
                arr[i]=0;
            }
                
        }
        return arr;
    }
    public static void main(String[] args) 
    {
       int [] num ={5, -3, 8, -1, 0};
       int [] result = negative(num);
       System.out.println(Arrays.toString(result)); 
    }
}
