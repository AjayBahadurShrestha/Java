import java.util.Scanner;
 
public class Q3 {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter any integer between 0 to 1000: ");
        int number = sc.nextInt();
 
        int sum = 0;
        int temp = number;          // keep the original number safe
 
        while (temp > 0) {
            sum = sum + temp % 10;  // add the last digit
            temp = temp / 10;       // remove the last digit
        }
 
        System.out.println("The sum of the digits in " + number + " is " + sum);
    }
}
