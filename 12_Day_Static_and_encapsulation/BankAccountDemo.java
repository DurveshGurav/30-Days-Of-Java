/**
 * Day 12: Static Members, Access Modifiers, Encapsulation, and toString()
 *
 * Compile: javac BankAccountDemo.java
 * Run:     java BankAccountDemo
 */
public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Alice", 500.0);
        BankAccount acc2 = new BankAccount("Bob", 1200.0);

        acc1.deposit(250.0);
        acc1.withdraw(100.0);
        acc2.withdraw(5000.0); // Safely blocked by encapsulation validation

        System.out.println(acc1); // Calls toString() automatically
        System.out.println(acc2);
        System.out.println("Total accounts created: " + BankAccount.getTotalAccounts());
    }
}

class BankAccount {
    // Static field shared across all instances of BankAccount
    private static int totalAccounts = 0;

    // Private fields enforce encapsulation (cannot be corrupted directly from outside)
    private final String owner;
    private double balance;

    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = Math.max(0.0, initialBalance);
        totalAccounts++;
    }

    // Static getter for class-level state
    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Deposit rejected: amount must be positive.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal rejected for " + owner + ": invalid or insufficient funds.");
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("BankAccount[owner=%s, balance=$%,.2f]", owner, balance);
    }
}
