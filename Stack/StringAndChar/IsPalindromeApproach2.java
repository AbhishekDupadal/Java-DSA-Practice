package DSA.StringAndChar;

//Proble : LeetCode 125
//Approach 2 : Build Clean String using string
public class IsPalindromeApproach2 
{

    //Test One String
    public static void testPalindrome(String input)
    {
        boolean answer = isPalindrome(input);

        System.out.println("Input :"+input);
        System.out.println("OutPut :"+answer);


    }

    public static boolean isPalindrome(String input)
    {
        //Step 1 ; conv to lower case
        input = input.toLowerCase();

        //step 2 -- us estring builder and append , dont use extra sytring object for cleaned
        StringBuilder cleaned = new StringBuilder();

        for(int i = 0; i < input.length(); i++)
        {
            char currentcharecter =input.charAt(i);
            if(Character.isLetterOrDigit(currentcharecter))
            {
                cleaned.append(currentcharecter);
            }
        }

        //reverse
        StringBuilder Revercebuilder = new StringBuilder(cleaned);
        Revercebuilder.reverse();

        //compare both string
        return cleaned.toString().equals(Revercebuilder.toString());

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
