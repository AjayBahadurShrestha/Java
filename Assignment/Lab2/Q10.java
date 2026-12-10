import java.util.Scanner;
 
public class Q10 {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
        String answer;
 
        do {
            System.out.println("The program is running...");
            System.out.println("Do you want to continue? (Yes/No): ");
            answer = sc.next();
        } while (answer.equalsIgnoreCase("Yes"));
 
        System.out.println("Program terminated. Goodbye!");
    }
}
