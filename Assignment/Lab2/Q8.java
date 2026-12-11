import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] arr = new double[100];
        double sum = 0;

        System.out.println("How many numbers you want to input at a time (max 100)? ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            System.out.print("Enter number: ");
            arr[i] = sc.nextDouble();
        }

        for(double x : arr)
            sum += x;

        System.out.println("Sum = " + sum);
    }
}