import java.util.Scanner;
 
public class Q11 {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter the investment amount: ");
        double investmentAmount = sc.nextDouble();
        System.out.println("Enter the annual interest rate (e.g. 5 for 5%): ");
        double annualInterestRate = sc.nextDouble();
        System.out.println("Enter the number of years: ");
        int numberOfYears = sc.nextInt();
 
        double futureInvestmentVal =
            investmentAmount * Math.pow(1 + annualInterestRate / 100, numberOfYears);
 
        System.out.println("The future investment value is "
            + String.format("%.2f", futureInvestmentVal));
    }
}
