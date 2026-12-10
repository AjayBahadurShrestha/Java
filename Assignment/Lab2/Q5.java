import java.util.Scanner;
 
public class Q5 {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter an ASCII code (0 to 128): ");
        int code = sc.nextInt();
 
        char character = (char) code;   // type casting: int -> char
 
        System.out.println("The  ASCII code " + code + " is '" + character + "'");
    }
}
