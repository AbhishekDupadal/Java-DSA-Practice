package DSA.StringAndChar;

public class IsPalindromApproach1 
{
    //Problem : LeetCode 125 -- valid Palindrome
    ///Approach 1 : Reverse String
    /// Class Used : String builder
    /// Reason : Less Objects and there is direct method to reverse in string builder
    /// Time complex :O(n)
    /// Space Complex : O(n)
    public static void main(String[] args) 
    {
       testPalindrome("Madam");
       testPalindrome("madam"); 
       testPalindrome("12321");
       testPalindrome("hello");
       testPalindrome("A man, a plan, a canel: Panama");
       testPalindrome("race a car");
       testPalindrome("A1@1a");
    }

    //Test one string

    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);

        System.out.println("Input :"+input);
        System.out.println("Output :"+answer);
    }

    //Logic part  -- return true if palindrome
    public static boolean isPalindrome(String input)
    {
        //step 1 -- convert everything to lower case
        input = input.toLowerCase();

        //step 2 -- keep Only Letters And Digits
        //Ignore Spaces, Commas, Full Stop, Colon etc

        String cleaned = "";
        
        for(int i = 0; i < input.length(); i++)
        {
            char currentCharecter = input.charAt(i);

            if(Character.isLetterOrDigit(currentCharecter))
            {
                cleaned =cleaned + currentCharecter;
            }
        }


        //Reverse
        StringBuilder builder = new StringBuilder(cleaned);
        String reversed = builder.reverse().toString();

        //compare
        return cleaned.equals(reversed);
    }
}
