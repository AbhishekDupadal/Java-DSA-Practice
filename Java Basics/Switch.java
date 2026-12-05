import java.util.*;
public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Day Number(1-7)");
        int day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                
                break;
            case 2:
                System.out.println("Tuesady");
                break;
            case 3:
                System.out.println("Wednsday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
        
            default:
                System.out.println("Invalid Number");
        }
    }
}