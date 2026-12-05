public class WrongReturnType {
    public static void main(String[] args) {
        int age = 25;
        //int age = 30; error-->Duplicate local variable age

        //fix 1
        int Age = 30;

        System.out.println(age);
        System.out.println(Age);
    
        fix 2 --update
        int age1 = 20;
  

//type miss match
int x =100;

//byte y = x;//Type mismatch: cannot convert from int to byte
//fix byte tagad int hakri
int y = x;
System.out.println(y);
  }
}