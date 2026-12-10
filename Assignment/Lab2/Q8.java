import java.util.Scanner;
 
public class Q8 {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
 
        double[] numbers = new double[100];   // capacity of 100
 
        System.out.println("How many numbers do you want to enter (max 100)? ");
        int count = sc.nextInt();
 
        if (count < 0 || count > 100) {
            System.out.println("Please enter a count between 0 and 100.");
            return;
        }
 
        for (int i = 0; i < count; i++) {
            System.out.println("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextDouble();
        }
 
        double sum = 0;
        for (double value : numbers) {   // for-each loop
            sum = sum + value;           // unused slots are 0.0, so they add nothing
        }
 
        System.out.println("The sum of all values is " + sum);
    }
}
