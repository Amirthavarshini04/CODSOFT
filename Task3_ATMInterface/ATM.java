import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

public class ATM {

    static Scanner scanner = new Scanner(System.in);
    static BankAccount account;

    public static void main(String[] args) {
        account = new BankAccount(10000.00);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║          WELCOME TO THE ATM 🏧       ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("\nEnter your PIN: ");
        String pin = scanner.next();

        if (!pin.equals("1234")) {
            System.out.println("❌ Invalid PIN! Access Denied.");
            return;
        }

        System.out.println("✅ PIN Accepted! Welcome!");

        while (true) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║              MAIN MENU               ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Check Balance                    ║");
            System.out.println("║  2. Deposit                          ║");
            System.out.println("║  3. Withdraw                         ║");
            System.out.println("║  4. Exit                             ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Choose an option (1-4): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Invalid input! Please enter 1-4.");
                continue;
            }

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("\n✅ Thank you for using our ATM!");
                    System.out.println("   Please collect your card. Goodbye! 👋");
                    return;
                default:
                    System.out.println("⚠️  Invalid option! Please choose 1-4.");
            }
        }
    }

    static void checkBalance() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.printf( "║  💰 Current Balance : Rs. %,.2f%n", account.getBalance());
        System.out.println("╚══════════════════════════════════════╝");
    }

    static void deposit() {
        System.out.print("\nEnter amount to deposit (Rs.): ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Invalid amount!");
            return;
        }

        if (account.deposit(amount)) {
            System.out.println("✅ Rs. " + amount + " deposited successfully!");
            System.out.printf("💰 New Balance: Rs. %,.2f%n", account.getBalance());
        } else {
            System.out.println("❌ Invalid amount! Please enter a positive value.");
        }
    }

    static void withdraw() {
        System.out.print("\nEnter amount to withdraw (Rs.): ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Invalid amount!");
            return;
        }

        if (account.withdraw(amount)) {
            System.out.println("✅ Rs. " + amount + " withdrawn successfully!");
            System.out.printf("💰 Remaining Balance: Rs. %,.2f%n", account.getBalance());
        } else if (amount <= 0) {
            System.out.println("❌ Invalid amount! Please enter a positive value.");
        } else {
            System.out.println("❌ Insufficient balance!");
            System.out.printf("💰 Available Balance: Rs. %,.2f%n", account.getBalance());
        }
    }
}