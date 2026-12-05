package DSA.StringAndChar;

public class IsPalindromeApproach3 
{
    //Problem : LeetCode 125 -- valid Palindrome
    ///Approach 3 : Two Pointer Approach    
    /// Class Used : String builder
    /// Reason : Less Objects and there is direct method to reverse in string builder
    /// Time complex :O(n)
    /// Space Complex : O(1)
    
    //Test one string
    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);

        System.out.println("Input"+input);
        System.out.println("Output:"+answer);
    }       

    public static boolean isPalindrome(String input)
    {
        //step 1 -- convert everything to lower case
        input = input.toLowerCase();

        //step 2 -- keep Only Letters And Digits
        //Ignore Spaces, Commas, Full Stop, Colon etc

        int left = 0;
        int right = input.length()-1;

        while(left < right)
        {
            while (left<right && !Character.isLetterOrDigit(input.charAt(left))) {
                left++;                
            }
            while(left < right && !Character.isLetterOrDigit(input.charAt(right)))
            {
                right++;
            }
        }

        return true;
    }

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
}
