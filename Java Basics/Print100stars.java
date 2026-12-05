public class Print100stars {

    public static void main(String[]args)
    {
        Print100Stars(5);
    }
    
    public static void Print100Stars(int countofstars)
    {
        for(int count=1; count<=countofstars; count++){
            for(int j=1; j<=count; j++){
        
            System.out.print("*");
        }
        System.out.println("");
        }
    }
}

