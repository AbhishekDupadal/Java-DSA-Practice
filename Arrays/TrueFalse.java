package DSA;

public class TrueFalse 

{
    public static boolean truefalse(int[]arr)
    {
        boolean increase = false;
        for(int i = 0; i <arr.length-1; i++)
            if(arr[i]  < arr[i+1])
                increase = true;

        return increase;
    }

    public static void main(String[] args) 
    {
        int [] num = {2, 5, 9, 14};
        boolean result = truefalse(num);
        System.out.println(result);

    }
}
