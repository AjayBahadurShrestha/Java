import java.util.Scanner;

class Customer {

    private String name, accountNumber;
    private double balance;

    Customer(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return this.name;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public void deposit(String acc, double amount) {
        if (acc.equals(this.accountNumber)) {
            if (amount > 0) {
                this.balance += amount;
                System.out.println("Deposit Successfully: " + amount);
            } else {
                System.out.println("Amount must be greater than 0");
            }
        } else {
            System.out.println("Invalid account number...");
        }
    }

    public void withdraw(String acc, double amount) {
        if (acc.equals(this.accountNumber)) {
            if (amount <= this.balance) {
                this.balance -= amount;
                System.out.println("Withdraw Successfully: " + amount);
            } else {
                System.out.println("Insufficient Funds! Current balance: " + this.balance);
            }
        } else {
            System.out.println("Invalid account number...");
        }
    }

    public void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Acc Number: " + this.accountNumber);
        System.out.println("Acc Balance: " + this.balance);
        System.out.println("-------------------------");
    }
}

class Bank {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Customer c1 = null;

        while (true) {

            System.out.println("\n1. Registration");
            System.out.println("2. View Profile");
            System.out.println("3. Check Balance");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Exit");

            System.out.print("Enter your Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {

                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Customer Acc No: ");
                String accountNumber = sc.nextLine();

                System.out.print("Enter Initial Balance: ");
                double balance = sc.nextDouble();
                sc.nextLine();

                c1 = new Customer(name, accountNumber, balance);

                System.out.println("Registration Successful.");

            } else if (ch == 2) {

                if (c1 != null) {
                    c1.display();
                } else {
                    System.out.println("Please register first.");
                }

            } else if (ch == 3) {

                if (c1 != null) {
                    System.out.println("Balance: " + c1.getBalance());
                } else {
                    System.out.println("Please register first.");
                }

            } else if (ch == 4) {

                if (c1 != null) {
                    System.out.print("Enter Account Number: ");
                    String acc = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    c1.deposit(acc, amount);
                }

            } else if (ch == 5) {

                if (c1 != null) {
                    System.out.print("Enter Account Number: ");
                    String acc = sc.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    c1.withdraw(acc, amount);
                }

            } else if (ch == 6) {

                System.out.println("Thank You...");
                break;

            } else {

                System.out.println("Invalid Choice!");

            }
        }

        sc.close();
    }
}