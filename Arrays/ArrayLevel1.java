package DSA;

public class ArrayLevel1 
{
    //Method - 1 : Print all elements --> Traversing an array
    void printElements(int [] arr)
    {
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
   

    //print method -2 :peint first middle and last -- index based access

    void printFirstMidLast(int[]arr)
    {
        System.out.println("First : "+ arr[0]);
        System.out.println("Mid : "+ arr[arr.length/2]);
        System.out.println("Last : "+ arr[arr.length-1]);
        

    }

    //Method 3 :Print length of an array

    void printArrayLength(int[]arr)
    {
        System.out.println("Length and address");
        System.out.println(arr.length);
        System.out.println(arr);
    }

        //Method 4 :Modify third element -- update array
    void modifyArray(int[]arr)
    {
        arr[2] = 100;

        System.out.println("After Modification");

        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]+" ");

        }

    }

    //method 5 : Demo of reference copy

    void referenceCopy(int[]arr)
    {
        int[] copy = arr;

        System.out.println("Before");

        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]);

        }
        copy[0] = 100;

        System.out.println("After");

        for(int i = 0; i<arr.length; i++)
        {
            System.out.println(arr[i]);
        }
    }

    //method 6 :Different types of arrays
    void differentTypeArr(int [] numbers, 
                            double[]salaries,
                            char[] grades,
                            boolean[] status,
                            String[] names)

    {
        System.out.println("Integer Array");
        {
            for(int i = 0; i <  numbers.length; i++)
            {
                System.out.println(numbers[i]);
            }
            //Homework: Print rest of them as above

        }

        System.out.println("Double Array");
        {
            for(int i = 0; i < salaries.length; i++)
            {
                System.out.println(salaries[i]);
            }
        }

        System.out.println("Character Array");
        {
            for(int i = 0; i < grades.length; i++)
            {
                System.out.println(grades[i]);
            }
        }

        System.out.println("Boolean Array");
        {
            for(int i = 0; i < status.length; i++)
            {
                System.out.println(status[i]);
            }
        }

        System.out.println("String Array");
        {
            for(int i = 0; i < names.length; i++)
            {
                System.out.println(names[i]);
            }
        }




    }

    void emptyArray(int[]arr)
    {
        System.out.println("Length"+arr.length);
        for(int i = 0; i <arr.length; i++)
        {
            System.out.println(arr[i]);
        }
    }

    void nullArray(int[] b)
    {
        System.out.println(b);
    }





    public static void main(String[] args) 
    {
        ArrayLevel1 obj = new ArrayLevel1();

        int[] arr = {10,20,30,40};

        obj.printElements(arr);
        obj.printFirstMidLast(arr);
        obj.printArrayLength(arr);
        obj.modifyArray(arr);
        obj.referenceCopy(arr);

        int [] numbers = {11, 12, 13};
        double [] salaries = {25000,35000.75};
        char [] grades = {'A','B','C'};
        boolean [] status = {true, false, true};
        String[] names = {"Abhi","Chandru","Sum"};

        obj.differentTypeArr(numbers,salaries,grades,status,names);


        int [] a  = {};
        obj.emptyArray(a);

        int [] b = null;
        obj.nullArray(b);


        }
}
