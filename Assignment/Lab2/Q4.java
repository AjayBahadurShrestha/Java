import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an uppercase letter: ");
        char upper = sc.next().charAt(0);

        char lower = Character.toLowerCase(upper);

        System.out.println("The lowercase letter is " + lower);
    }
}