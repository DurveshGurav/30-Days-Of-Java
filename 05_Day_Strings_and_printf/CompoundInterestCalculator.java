import java.util.Scanner;

/**
 * Day 5 Project: Compound Interest Calculator + String & printf Demo
 * Formula: A = P * (1 + r / n)^(n * t)
 *
 * Compile: javac CompoundInterestCalculator.java
 * Run:     java CompoundInterestCalculator
 */
public class CompoundInterestCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== COMPOUND INTEREST CALCULATOR ===");

        System.out.print("Enter your account holder name: ");
        String rawName = scanner.nextLine();
        String cleanName = rawName.trim().toUpperCase();

        System.out.print("Enter the principal amount ($): ");
        double principal = scanner.nextDouble();

        System.out.print("Enter the annual interest rate (in %): ");
        double ratePercent = scanner.nextDouble();
        double rate = ratePercent / 100.0;

        System.out.print("Enter times compounded per year (e.g., 12 for monthly): ");
        int timesCompounded = scanner.nextInt();

        System.out.print("Enter number of years: ");
        int years = scanner.nextInt();

        // A = P * (1 + r/n)^(n*t)
        double amount = principal * Math.pow(1 + (rate / timesCompounded), timesCompounded * years);
        double interestEarned = amount - principal;

        System.out.println("\n--- ACCOUNT SUMMARY ---");
        System.out.printf("Holder:          %s%n", cleanName);
        System.out.printf("Principal:       $%,.2f%n", principal);
        System.out.printf("Annual Rate:     %.2f%%%n", ratePercent);
        System.out.printf("Time Period:     %d years (%d/yr)%n", years, timesCompounded);
        System.out.printf("Interest Earned: $%,.2f%n", interestEarned);
        System.out.printf("Final Balance:   $%,.2f%n", amount);

        scanner.close();
    }
}
