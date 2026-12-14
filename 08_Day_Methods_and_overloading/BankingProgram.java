import java.util.Scanner;

/**
 * Day 8 Project: Console Banking Program
 * Demonstrates methods, parameters, return values, method overloading, and scope.
 *
 * Compile: javac BankingProgram.java
 * Run:     java BankingProgram
 */
public class BankingProgram {

    static Scanner scanner = new Scanner(System.in); // Class-level scope shared across methods

    public static void main(String[] args) {
        double balance = 0.0;
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            System.out.print("Enter your choice (1-4): ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> {
                    isRunning = false;
                    System.out.println("Thank you for banking with JavaBank!");
                }
                default -> System.out.println("Invalid choice. Please select 1-4.");
            }
        }

        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n=== JAVA BANK ===");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
    }

    static void showBalance(double balance) {
        System.out.printf("Current Balance: $%,.2f%n", balance);
    }

    // Overloaded deposit: interactive prompt version
    static double deposit() {
        System.out.print("Enter amount to deposit: $");
        double amount = scanner.nextDouble();
        return deposit(amount); // Calls overloaded helper
    }

    // Overloaded deposit: validates a given amount
    static double deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than $0.00.");
            return 0.0;
        }
        System.out.printf("Deposited $%,.2f%n", amount);
        return amount;
    }

    static double withdraw(double balance) {
        System.out.print("Enter amount to withdraw: $");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return 0.0;
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
            return 0.0;
        }

        System.out.printf("Withdrew $%,.2f%n", amount);
        return amount;
    }
}
