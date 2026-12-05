package DSA.StringAndChar;

public class MetaCharsQuantifiers 
{
    public static void checkDigit()
    {
        String str = "8";
        System.out.println(str.matches("\\d")); //extra var alli store aagide -- true
        System.out.println("A".matches("\\d")); //directly -- false
        System.out.println();
    }


    //2) \w -- matches one word character
    // equals to -- a-z, 0-9, A-Z

    public static void checkWord()
    {
        System.out.println("A".matches("\\w"));
        System.out.println("9".matches("\\w"));
        System.out.println("@".matches("\\w"));
        System.out.println("_".matches("\\w"));
        System.out.println(" ".matches("\\w"));
        System.out.println();
}

    //3)  \D -- matches anything except digits
    public static void checkNonDigit()
    {
        System.out.println("A".matches("\\D"));
        System.out.println("5".matches("\\D"));
        System.out.println("@".matches("\\D"));
        System.out.println();

    }

    //4)  \s -- Matches one white space
    public static void checkSpace()
    {
        System.out.println(" ".matches("\\s"));
        System.out.println("A".matches("\\s"));
        System.out.println("@".matches("\\s"));
        System.out.println();
    }

    // 5) -- matches any non white spaces
    public static void checkNonSpace()
    {
        System.out.println("A".matches("\\S"));
        System.out.println(" ".matches("\\S"));
        System.out.println("".matches("\\S"));
        System.out.println();
    }

    // 6) -- matches spacial chars(non word chars)

    public static void checkNonWord()
    {
        System.out.println("@".matches("\\W"));
        System.out.println("#".matches("\\W"));
        System.out.println("A".matches("\\W"));
        System.out.println();
        
    }


    //star operator







    //2) plus operator
    public static void plusQuant()
    {
        String s1 ="abc";
        String s2 = "";
        String s3 = "aaabbb";

        System.out.println(s1.matches("[abc]+"));
        System.out.println(s2.matches("[abc]+"));
        System.out.println(s3.matches("[abc]+"));
        System.out.println();
    }

    //exact count --{count}

    public static void exactCountQuant()
    {
        String s1 = "abc";
        String s2 = "ab";
        String s3 = "abcd";

        System.out.println(s1.matches("[abc]{3}"));
        System.out.println(s2.matches("[abc]{3}"));
        System.out.println(s3.matches("[abc]{3}"));
        System.out.println();

    }

    //{min, max}
    public static void minMaxQuant()
    {
        String s1 = "abccba";
        String s2 = "ab";
        String s3 = "abccbaaa";

        System.out.println(s1.matches("[abc]{3,7}"));
        System.out.println(s2.matches("[abc]{3,7}"));
        System.out.println(s3.matches("[abc]{3,7}"));
        System.out.println();
    }

    //? -- 0 or 1
    public static void qstnMarkQuant()
    {
        String s1 = "ac";
        String s2 = "abc";
        String s3 = "abbc";

        System.out.println(s1.matches("ab?c"));
        System.out.println(s2.matches("ab?c"));
        System.out.println(s3.matches("ab?c"));
        System.out.println();

    }



    public static void main(String[] args) 
    {
        checkDigit();

        checkWord();

        checkNonDigit();

        checkSpace();

        checkNonSpace();

        checkNonWord();



        plusQuant();

        exactCountQuant();

        minMaxQuant();

        qstnMarkQuant();
    }
}
