import java.awt.Toolkit;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Day 20 Project: Console Alarm Clock (java.time + Runnable/Thread + Beep)
 *
 * Compile: javac AlarmClock.java
 * Run:     java AlarmClock
 */
public class AlarmClock {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;

        System.out.println("=== JAVA CONSOLE ALARM CLOCK ===");
        System.out.println("Current time: " + LocalTime.now().format(formatter));

        while (alarmTime == null) {
            System.out.print("Enter alarm time (24h HH:mm:ss, e.g. 14:30:00): ");
            String input = scanner.nextLine().trim();
            try {
                alarmTime = LocalTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid format! Please use HH:mm:ss.");
            }
        }

        AlarmTask alarmTask = new AlarmTask(alarmTime, formatter, scanner);
        Thread alarmThread = new Thread(alarmTask);
        alarmThread.start();
    }
}

class AlarmTask implements Runnable {
    private final LocalTime alarmTime;
    private final DateTimeFormatter formatter;
    private final Scanner scanner;

    AlarmTask(LocalTime alarmTime, DateTimeFormatter formatter, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.formatter = formatter;
        this.scanner = scanner;
    }

    @Override
    public void run() {
        System.out.println("Alarm set for " + alarmTime.format(formatter) + "...");

        while (LocalTime.now().isBefore(alarmTime)) {
            try {
                Thread.sleep(1000);
                System.out.print("\rCurrent Time: " + LocalTime.now().format(formatter));
            } catch (InterruptedException e) {
                System.out.println("\nAlarm thread interrupted.");
                return;
            }
        }

        System.out.println("\n\n*** WAKE UP! ALARM TRIGGERED! ***");
        System.out.println("Press ENTER to stop the alarm...");

        // Ring beep in a background loop until user presses Enter
        Thread beeper = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                Toolkit.getDefaultToolkit().beep();
                try {
                    Thread.sleep(700);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        beeper.start();

        scanner.nextLine();
        beeper.interrupt();
        scanner.close();
        System.out.println("Alarm stopped.");
    }
}
