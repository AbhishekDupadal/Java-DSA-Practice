package DSA.StringAndChar;

public class Regex 
{
    public static void main(String[] args) 
    {
        String str = "a";

        System.out.println(str.matches("."));

        System.out.println(str.matches("[abc]"));

        System.out.println(str.matches("[abc][vz]"));

        System.out.println(str.matches("[^abc]"));

        System.out.println(str.matches("[a-z1-7]"));

        System.out.println(str.matches("A|B"));

        System.out.println(str.matches("XZ"));


        //check if str ="10100110" is binary
        String str1 = "10100110";
        System.out.println();
        System.out.println(str1.matches("[0-1]+"));

        //"234ABF" -- Hexadecimal

        String str2 = "234ABF";
        System.out.println();
        System.out.println(str2.matches("[0-9A-F]+"));

        //Validate date "01/12/2000"

       // String str3 = ""

        //Practice
        //Count words starting with A

        String[] arr = {"Apple", "Ant", "Ball", "Animal", "Cat"};
        int count = 0;

        for(int i = 0; i<arr.length; i++ )

        if(arr[i].startsWith("A"))
        {
            count++;
        }

        System.out.println("Cont of words starting with A :"+count);

        //Print file names ending with .pdf

        String[] files = {
    "resume.pdf",
    "photo.jpg",
    "report.pdf",
    "notes.docx",
    "data.pdf"
    };
    for(int i = 0; i < files.length; i++)
    {
        if(files[i].endsWith(".pdf"))
        {
            System.out.println(files[i]);
        }
    }

    //Check whether first and last characters are the same

    String s = "Abhi";
    if(s.charAt(0)==s.charAt(s.length()-1))
    {
        System.out.println("First And Last Charecters Are Same");
    }
    else
    {
        System.out.println("First And Last Charecters Are Not Same");
    }





    }
}
