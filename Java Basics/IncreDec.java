public class IncreDec 
{
    public static void main(String[] args) 
    {
        //=========Section  - 1========
        System.out.println("Section - 1:Post Increment And Pre Increment");
        int a =10;

        System.out.println(a++);
        System.out.println(a);

        System.out.println(a++);
        System.out.println(a);

        System.out.println(++a);
        System.out.println(a);

        System.out.println(a++);
        System.out.println(a);

        System.out.println("Section - 2: Post decrement and pre decrement");

        int b = 14;

        System.out.println(b--);
        System.out.println(b);

        System.out.println(--b);
        System.out.println(b);

        System.out.println(b--);
        System.out.println(b);

        System.out.println(b--);
        System.out.println(b);

        System.out.println("Section - 3: Assignment with post incre");

        int c = 10;

        int d = c++;

        System.out.println(d);
        System.out.println(c);

        System.out.println("section - 4:Assignment with pre increment");
        int e = 10;
        int f = ++e;

        System.out.println(e);
        System.out.println(f);
        System.out.println();

        System.out.println("Section - 5:simple expression");

        int g = 10;

        System.out.println(g++ + 5);
        System.out.println(g);

        System.out.println(++g + 5);
        System.out.println(g);

        System.out.println("Section - 6: complex expression");

        int h = 10;

        System.out.println(h++ + ++h);
        System.out.println(h++ - ++h);
        System.out.println(++h - ++h);
        System.out.println(++h - h++);
        System.out.println(h);
        System.out.println(++h - (--h));
        System.out.println(h);

        System.out.println("Section - 7: Character");

        char ch1 = 'A';
        System.out.println(ch1++);
        System.out.println(ch1);
        System.out.println(++ch1);
        System.out.println(ch1);

        System.out.println("section - 8: Character decrement");
        char ch2 = 'D';
        System.out.println(ch2--);
        System.out.println(ch2);
        System.out.println(--ch2);
        System.out.println(ch2);
    }

}
