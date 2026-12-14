import java.util.Random;
import java.util.Scanner;

/**
 * Day 4 Project: Shopping Cart Calculator + Math & Random Demo
 *
 * Compile: javac ShoppingCartCalculator.java
 * Run:     java ShoppingCartCalculator
 */
public class ShoppingCartCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== JAVA MART SHOPPING CART ===");

        System.out.print("What item would you like to buy? ");
        String item = scanner.nextLine();

        System.out.print("What is the price for each ($)? ");
        double price = scanner.nextDouble();

        System.out.print("How many would you like? ");
        int quantity = scanner.nextInt();

        // Arithmetic calculation
        double subtotal = price * quantity;
        double taxRate = 0.08;
        double tax = subtotal * taxRate;
        double total = subtotal + tax;

        // Bonus: random lucky discount (0%, 5%, or 10%)
        int discountPercent = random.nextInt(3) * 5; // 0, 5, or 10
        double discountAmount = total * (discountPercent / 100.0);
        double finalTotal = Math.round((total - discountAmount) * 100.0) / 100.0;

        System.out.println("\n--- RECEIPT ---");
        System.out.println("Item:     " + quantity + " x " + item);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Tax (8%): $" + Math.round(tax * 100.0) / 100.0);
        System.out.println("Lucky Discount: " + discountPercent + "% (-$" + Math.round(discountAmount * 100.0) / 100.0 + ")");
        System.out.println("Final Total: $" + finalTotal);

        scanner.close();
    }
}
