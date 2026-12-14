import java.util.Random;
import java.util.Scanner;

/**
 * Day 17 Project: Console Slot Machine using Enums
 *
 * Compile: javac SlotMachine.java
 * Run:     java SlotMachine
 */
public class SlotMachine {

    enum Symbol {
        CHERRY("🍒", 2),
        WATERMELON("🍉", 3),
        LEMON("🍋", 4),
        BELL("🔔", 5),
        STAR("⭐", 10);

        private final String icon;
        private final int multiplier;

        Symbol(String icon, int multiplier) {
            this.icon = icon;
            this.multiplier = multiplier;
        }

        public String getIcon() {
            return icon;
        }

        public int getMultiplier() {
            return multiplier;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int balance = 100;

        System.out.println("*************************");
        System.out.println("  WELCOME TO JAVA SLOTS  ");
        System.out.println("  Symbols: 🍒 🍉 🍋 🔔 ⭐ ");
        System.out.println("*************************");

        while (balance > 0) {
            System.out.println("\nCurrent balance: $" + balance);
            System.out.print("Place your bet amount (0 to cash out): $");
            int bet = scanner.nextInt();
            scanner.nextLine();

            if (bet == 0) {
                break;
            }
            if (bet < 0 || bet > balance) {
                System.out.println("Invalid bet! Enter between $1 and $" + balance + ".");
                continue;
            }

            balance -= bet;
            Symbol[] row = spinRow(random);
            printRow(row);

            int payout = calculatePayout(row, bet);
            if (payout > 0) {
                System.out.println("YOU WON $" + payout + "!");
                balance += payout;
            } else {
                System.out.println("Sorry, no match this spin.");
            }
        }

        System.out.println("\nGAME OVER! Final balance: $" + balance);
        scanner.close();
    }

    static Symbol[] spinRow(Random random) {
        Symbol[] values = Symbol.values();
        Symbol[] row = new Symbol[3];
        for (int i = 0; i < 3; i++) {
            row[i] = values[random.nextInt(values.length)];
        }
        return row;
    }

    static void printRow(Symbol[] row) {
        System.out.println("***************");
        System.out.printf(" %s | %s | %s %n",
                row[0].getIcon(), row[1].getIcon(), row[2].getIcon());
        System.out.println("***************");
    }

    static int calculatePayout(Symbol[] row, int bet) {
        if (row[0] == row[1] && row[1] == row[2]) {
            return bet * row[0].getMultiplier() * 2; // Jackpot: 3 matching
        } else if (row[0] == row[1] || row[1] == row[2] || row[0] == row[2]) {
            Symbol matched = (row[0] == row[1] || row[0] == row[2]) ? row[0] : row[1];
            return bet * matched.getMultiplier(); // Pair match
        }
        return 0;
    }
}
