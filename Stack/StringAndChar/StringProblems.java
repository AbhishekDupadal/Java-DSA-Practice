package DSA.StringAndChar;

public class StringProblems {

    //for char array
    public static void largestChar()
    {
        char[] name = {'J','a','v','a'};

        char largest = name[0];

        for(int i = 1; i < name.length; i++)
        {
            if(name[i] > largest)
            {
                largest = name[i];
            }
        }
        System.out.println("Largest:"+largest);
        System.out.println();
    }

    //reverse char array
    public static void revCharArray()
    {
        char[] name = {'J','a','v','a'};

        int left = 0;
        int right = name.length-1;

        while(left < right)
        {
            char temp = name[left];
            name[left] = name[right];
            name[right] = temp;

            left++;
            right--;
        }
        System.out.println("After Swap");

        for(char ch : name)
        {
            System.out.println(ch);
        }
        System.out.println();
    }
   
   //reverse string

   public static void reverseString()
   {
    String name = "Java";

    String answer = "";

    for(int i = name.length()-1; i >= 0; i--)
    {
        answer = answer + name.charAt(i);  //concatination
    }
    System.out.println("After Concatination  :"+answer);
   }
   
   //length of last word
   public static void lengthOfLastWord()
   {
    String sentence = "Hello World";

    int count = 0;

    int i = sentence.length() - 1;

    //ignore trailing spaces
    while(i>=0 && sentence.charAt(i) == ' ')
    {
        i--;
    }

    //count words

    while(i >= 0 && sentence.charAt(i) != ' ')
    {
        count++;
        i--;
    }
    System.out.println(count);
   }

   //LeetCode 557 - reverse words
   
    public static void reverseWords() {

        char[] sentence = {'L', 'e', 't', '\'', 's', ' ', 'c', 'o', 'd', 'e'};

        int start = 0;

        for (int end = 0; end <= sentence.length; end++) {

            if (end == sentence.length || sentence[end] == ' ') {

                int left = start;
                int right = end - 1;

                while (left < right) {

                    char temp = sentence[left];
                    sentence[left] = sentence[right];
                    sentence[right] = temp;

                    left++;
                    right--;
                }

                start = end + 1;
            }
        }

        System.out.println(sentence);
    }


   //LeetCode 2114--maximum number of words in sentence
   public static void maxWords()
   {
    String[] sentences = {"I love java","Java is very easy","I love DSA"};

    int maxWords = 0;

    for(int i = 0; i <sentences.length; i++)
    {
        int word = 1;

        for(int j = 0; j < sentences[i].length(); j++)
        {
            if(sentences[i].charAt(j) == ' ' )
            {
                word++;

            }
        }

        //compare word and max words to get max words
        if(word > maxWords)
        {
            maxWords = word;
        }
    }
    System.out.println("Max words :" +maxWords);
   }


    //Inbuilt String Methods

    //toCharArray()
    //Converts String Into Array
    //Need: As strings are immutable we were in need of conv to char array
    //syntax : char[]arr = str.toCharArray();

    public static void demoToCharArray()
    {
        String name  = "Algo";

        char[] arr = name.toCharArray();

        System.out.println("Original "+name);

        System.out.println("Char Array ");

        for(char ch : arr)
        {
            System.out.print(ch+" ");
        }
        System.out.println();
}


    ///equals() -- compares two strings exact equality
    /// actually equals compare the contents
    /// syntax see even case sensitive letters too
    public static void demoEquals()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));

        System.out.println();
    }

    //equalsIgnoreCase() -- compares two strings but wont consider case sensitive letters
    //upper case and lower case letters are treated as equal
    //syntax : str1.equalsIgnoreCase(str2)
     public static void demoEqualsIgnoreCase()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1.equalsIgnoreCase(str3));

        System.out.println();
    }

    //compareTo -- compares string lexicographically
    ///returns : 0 -- if strings are equal
    /// <0 -- if first string comes after bfr second
    /// >0 -- if first string comes after second
    /// comparison is based on unicode values
    /// syntax : str1.compareTo(str2)

    public static void demoCompareTo()
    {
        String str1 ="Apple";
        String str2 = "Banana";
        String str3 = "Apple";
        String str4 = "App";

        System.out.println(str1.compareTo(str4));
        System.out.println(str1.compareTo(str2));
        System.out.println(str1.compareTo(str3));
        System.out.println(str2.compareTo(str1));

        System.out.println();
    }

    //compareToIgnoreCase()
    public static void demoCompareToIgnoreCase()
    {
        String str1 ="Java";
        String str2 = "java";
        String str3 = "Python";
        

        
        System.out.println(str1.compareToIgnoreCase(str2));
        System.out.println(str1.compareToIgnoreCase(str3));
        System.out.println(str2.compareToIgnoreCase(str1));

    }

    ///searching methods
    /// contains - - checks if the string contains another string
    /// Return type : boolean
    /// used : search, check domain name, validation,
    /// Synax : string.contains("text");
    
    public static void demoContains()
    {
        String sentence = "Java Python CPP";

        System.out.println(sentence.contains("Python"));
        System.out.println(sentence.contains("Abhi"));
    }

    ///Trim() -- removes leading and trailing spaces only
    /// Does not remove spaces between words
    /// return type : string
    /// used : user input, reading file, database values
    
    public static void demoTrim()
    {
        String name = "    Abhi is powerfull    ";

        System.out.println(name.trim());
    }

    ///split() --  breaks a string into pieces(seperator is removed)
    /// return type : string[]
    /// used : CSV Files, sentences, names, Tokenization
    
    public static void demoSplit()
    {
        String str = "Java Python C CPP";

        String[] words = str.split(" ");

        for(String word : words) // result is array so we need loop to print
        {
            System.out.print(word);
        }
        System.out.println();
    }

    ///substring(begin index) -- returns charecters from begin index till end 
    
    public static void demoSubstring()
    {
        String str = "Programming";

        System.out.println(str.substring(3));
    }

    //substring(begin end) -- returns charecters within the range

    public static void demoSubstringWithinRange()
    {
        String str = "Programming";

        System.out.println(str.substring(3,7));
    }


    ///indexof() -- returns first occurence if found , if not found returns - 1
    /// used : search , parsing, validation
    public static void demoIndexOf()
    {
        String name = "Java";

        System.out.println(name.indexOf('v'));

        System.out.println();
    }

    ///other indexOf methods -- explore
    /// lastIndexOf --all
    /// 
    /// valeOf() -- converts primitive data into string
    /// overload method
    /// int, double, float, long , boolean , char etc
    /// used : concatination, Display , File Writing
    

    public static void demoValueOf()
    {
        int number = 100;

        String str = String.valueOf(number);

        System.out.println(str);
    }


    //Matches()

    ///regular expression :
    /// dot -- everything except newline, only single chars
    /// dot contains - letters, spcl chars, numbers etc except newline

    public static void demoMatches()
    {
        String str = "a";

        System.out.println(str.matches("."));

        System.out.println();
    }





    public static void main(String[] args) 
    {
        //char[] name = {'J','a','v','a'};

      largestChar();

      revCharArray();

      reverseString();

      lengthOfLastWord();

      reverseWords();

      maxWords();

      demoToCharArray();

      demoEquals();

      demoEqualsIgnoreCase();

      demoCompareTo();

      demoCompareToIgnoreCase();

      demoContains();

      demoTrim();

      demoSplit();

      demoSubstring();

      demoSubstringWithinRange();

      demoIndexOf();

      demoValueOf();

      demoMatches();
    }
}
