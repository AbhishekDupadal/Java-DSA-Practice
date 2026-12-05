package DSA.StringAndChar;

public class Practice 
{
    //Write a program to print a string.
public static void printString()
{

    String name = "Abhi";
    System.out.println(name);
}

//Find the length of a string.
public static void lengthOfString()
{
    String name = "Abhi";
    char [] ch = name.toCharArray();

    int count = 0;
    for(int i = 0; i < ch.length; i++)
    {
        count++;
    }
    System.out.println(count);
}
   
//Reverse a string.

public static void reverseString()
{
    String name = "Abhi";
    String reverse = "";

    for(int i = name.length()-1; i >= 0; i--)
    {
        reverse = reverse + name.charAt(i);
    }
    System.out.println(reverse);
}

//Check whether a string is a palindrome

public static void checkPalindrom()
{
    String name = "aba";
    String reverse = "";

    for(int i = name.length()-1; i >= 0; i--)
    {
        reverse = reverse + name.charAt(i);
    }
    if(name.equals(reverse))
    {
        System.out.println("Palindrome");
    }
    else
    {
        System.out.println("Not a palindrome");
    }
}

//Count the number of vowels in a string.

public static void countVowels()
{
    String name = "Abhi";
    int count = 0;
    for(int i = 0; i < name.length(); i++)
    {
        char ch = name.charAt(i);
        {
            if(ch == 'a' || ch == 'e' || ch == 'i' ||
           ch == 'o' || ch == 'u' ||
           ch == 'A' || ch == 'E' || ch == 'I' ||
           ch == 'O' || ch == 'U')
           {
            count++;
           }
        }

       
    }
    System.out.println("Count of Vowels : "+count);
}

//Count the number of consonants in a string

public static void countOfConsonants()
{
    String name = "Abhi";
    int count = 0;

    for(int i = 0;  i< name.length(); i++)
    {
        char ch = name.charAt(i);
        {
           if(ch != 'a' && ch != 'e' && ch != 'i' &&
           ch != 'o' && ch != 'u' &&
           ch != 'A' && ch != 'E' && ch != 'I' &&
           ch != 'O' && ch != 'U')
           {
            count++;
           }
        }
    }
    System.out.println("Count Of Consonants : "+count);
}

public static void main(String[] args) 
   {
    printString();
    lengthOfString();
    reverseString();
    checkPalindrom();
    countVowels();
    countOfConsonants();


   } 
}
