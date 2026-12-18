
abstract class BankAccount {

    // Private data members
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private double annualInterestRate;

    // Constructor
    public BankAccount(String accountNumber,
                       String accountHolderName,
                       double balance,
                       double annualInterestRate) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
    }

    // Getters and Setters

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("Annual Interest Rate: " + annualInterestRate + "%");
    }

    // Abstract method
    public abstract double calculateInterest();
}


// SavingsAccount subclass
class SavingsAccount extends BankAccount {

    private double bonusInterestRate;

    // Constructor
    public SavingsAccount(String accountNumber,
                          String accountHolderName,
                          double balance,
                          double annualInterestRate,
                          double bonusInterestRate) {

        super(accountNumber, accountHolderName,
              balance, annualInterestRate);

        this.bonusInterestRate = bonusInterestRate;
    }

    // Getter and Setter
    public double getBonusInterestRate() {
        return bonusInterestRate;
    }

    public void setBonusInterestRate(double bonusInterestRate) {
        this.bonusInterestRate = bonusInterestRate;
    }

    // Overriding abstract method
    public double calculateInterest() {

        return getBalance() *
               (getAnnualInterestRate() + bonusInterestRate) / 100;
    }
}


// Main class
public class Main {

    public static void main(String[] args) {

        // Creating SavingsAccount object
        SavingsAccount account = new SavingsAccount(
            "ACC101",
            "John",
            10000,
            5,
            2
        );

        // Display account details
        account.displayAccountDetails();

        // Deposit money
        account.deposit(2000);

        // Withdraw money
        account.withdraw(1000);

        // Display updated balance
        System.out.println("\nUpdated Balance: " +
                           account.getBalance());

        // Calculate interest
        System.out.println("Calculated Interest: " +
                           account.calculateInterest());
    }
}
