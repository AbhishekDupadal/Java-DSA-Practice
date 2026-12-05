package DSA.StringAndChar;

    public class StringsB2 {

    static void charArray()
    {
        char[] c1 = new char[5];
        for (int i = 0; i < c1.length; i++) {
            System.out.println(c1[i]+"");
        }

        char[] c2 = {'A','B','C','D'};
        for (int i = 0; i < c2.length; i++) {
            System.out.println(c2[i]);
            
        }
        // System.out.println(c2);
        
        char[] c3 = {65,66,67,68,69};
        System.out.println(c3);

        char[] c4 = new char[5];
        c4[0] = 'A';
        c4[1] = 'B';
        System.out.println(c4);  //without the loop it can print
    }

    static void stringArray()
    {
        String name = "Abhishek";
        System.out.println(name);
        System.out.println(name.length());

    }

    // 1. take input as a char array--> your name
    // vowels count

    static int Demo(char[] ch)
    {
        int count = 0;

        for (int i = 0; i < ch.length; i++) 
        {
            if(ch[i]=='A' || ch[i]=='E' ||ch[i]=='I' || ch[i]=='O'|| ch[i]=='U' || ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u')
            {
                count++;
            }
            
        }
        return count;
        
    }

    static void Demo2()
    {
        char[] name = {'A','b','h','I'};     // String name = "ShiV"

        int count = 0;

        for (int i = 0; i < name.length; i++)   // name.length()
        {
            if(name[i] >= 'A' && name[i] <= 'Z')   //charAt()
            {
                count++;
            }
            
        }
        System.out.println("Demo2 : "+count);
    }

    static void Demo3()
    {
        String st = "A1B2C3";

        int count = 0;

        for (int i = 0; i < st.length(); i++) 
        {
            if(st.charAt(i) >= '0' && st.charAt(i) <= '9')
            {
                count++;
            }
            
        }
        System.out.println("Demo3 :"+count);
    }

    static void countSpecialChar()
    {
        String sp = "A1!@B2$*C89^";

        int count = 0;

        for (int i = 0; i < sp.length(); i++) 
        {
            if(!((sp.charAt(i) >='A' && sp.charAt(i) <='Z') ||
                (sp.charAt(i) >='0' && sp.charAt(i) <='9') ||
                (sp.charAt(i) >='a' && sp.charAt(i) <='z')))
                {
                    count++;
                }   
        }
        System.out.println("Special charecter "+count);
    }

    static void searchChar()
    {
        char[] ch = {'J','A','V','A'};

        char key = 'J';

        boolean found = false;

        for (int i = 0; i < ch.length; i++) {

        if(ch[i]==key)
        {
            found = true;
            break;
        }
    }
        if(found){
            System.out.println(key+ " "+"found");
        }
        else{
            System.out.println(key+" not found");
        }
    }

//  Find The largest character        ***********LEETCODE QUESTIONS*********
//  Find the Smallest                             704 --> to lowercase
//  Replace vowels with "*"                        58 --> length last array
//  replace digit with "#"                        557 --> Reverse Word
//  check palinderome                             2114 --> 

    
    public static void main(String[] args) {
        
        // char ch = 'A';
        // char ch1 = 65;
        // System.out.println(ch);
        // System.out.println((char)(ch+1));
        // System.out.println((char)(ch+32));

        // System.out.println((int)(ch));

        // System.out.println(ch1);

        char[] name = {'S','h','i','v','a','n','a','n','d'};
        System.out.println(Demo(name));

        Demo2();
        Demo3();
        countSpecialChar();
        searchChar();

        

        // charArray();
        // stringArray();

    }
}

    

