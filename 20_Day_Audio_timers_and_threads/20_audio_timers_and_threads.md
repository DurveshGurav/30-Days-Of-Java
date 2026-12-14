<div align="center">
  <h1>30 Days Of Java: Day 20 - Date/Time, Audio & Threads</h1>
  <sub>Working with <code>java.time</code>, background <code>Thread</code> / <code>Runnable</code> tasks, timers, WAV audio playback, and a Console Alarm Clock.</sub>
</div>

[<< Day 19](../19_Day_File_handling/19_file_handling.md) | [Day 21 >>](../21_Day_Swing_windows_and_frames/21_swing_windows_and_frames.md)

- [📘 Day 20](#-day-20)
  - [Modern Date & Time (`java.time`)](#modern-date--time-javatime)
  - [Multithreading (`Thread` & `Runnable`)](#multithreading-thread--runnable)
  - [Scheduled Timers (`java.util.Timer` & `TimerTask`)](#scheduled-timers-javautiltimer--timertask)
  - [Playing `.wav` Audio with `javax.sound.sampled`](#playing-wav-audio-with-javaxsoundsampled)
  - [Project: Console Alarm Clock](#project-console-alarm-clock)
  - [💻 Exercises - Day 20](#-exercises---day-20)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 20

## Modern Date & Time (`java.time`)

Java 8 introduced the clean `java.time` package:

```java
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

LocalDate today = LocalDate.now();
LocalTime now = LocalTime.now();
LocalDateTime dateTime = LocalDateTime.now();

DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
System.out.println(dateTime.format(fmt));
```

---

## Multithreading (`Thread` & `Runnable`)

**Multithreading** allows multiple tasks to run concurrently (for example, keeping a clock ticking while still listening for keyboard input). Two ways to create a thread:

1. **Extend `Thread`** (`class MyThread extends Thread { public void run() { ... } }`)
2. **Implement `Runnable`** (preferred, because your class can still `extends` another class):

```java
Runnable job = () -> {
    System.out.println("Running on background thread!");
};
Thread thread = new Thread(job);
thread.start(); // Always call start(), NOT run()!
```

Pause execution cleanly with `Thread.sleep(1000);` (1000 ms = 1 second).

---

## Scheduled Timers (`java.util.Timer` & `TimerTask`)

For recurring console tasks (like a countdown timer), `java.util.Timer` runs a `TimerTask` on a fixed period:

```java
Timer timer = new Timer();
timer.scheduleAtFixedRate(new TimerTask() {
    int count = 5;
    @Override
    public void run() {
        System.out.println(count--);
        if (count < 0) timer.cancel();
    }
}, 0, 1000);
```

*(Note: For Swing GUIs starting on Day 21, we will use `javax.swing.Timer` instead so updates stay on the GUI thread.)*

---

## Playing `.wav` Audio with `javax.sound.sampled`

Java's built-in sound API plays uncompressed `.wav` files directly with zero third-party libraries:

```java
File audioFile = new File("alarm.wav");
try (AudioInputStream stream = AudioSystem.getAudioInputStream(audioFile)) {
    Clip clip = AudioSystem.getClip();
    clip.open(stream);
    clip.start(); // Use clip.loop(Clip.LOOP_CONTINUOUSLY) for background music
}
```

---

## Project: Console Alarm Clock

Compile and run [`AlarmClock.java`](./AlarmClock.java) (uses `Toolkit.getDefaultToolkit().beep()` so it runs out of the box with no external `.wav` required):

```shell
cd 20_Day_Audio_timers_and_threads
javac AlarmClock.java
java AlarmClock
```

---

🌕 Milestone reached—you completed Days 11–20! Tomorrow we open our first graphical window with **Java Swing**.

## 💻 Exercises - Day 20

### Exercises: Level 1

1. Print the current date and time formatted as `"EEEE, MMM dd yyyy - hh:mm a"`.
2. Create a `Runnable` that prints `"Tick..."` 5 times with a 1-second `Thread.sleep(1000)` delay between prints.

### Exercises: Level 2

1. Build a **Countdown Timer** using `java.util.Timer` and `TimerTask` that counts down from a user-entered number of seconds and prints `"TIME'S UP!"`.
2. Run two threads simultaneously: one printing even numbers `2..20` and one printing odd numbers `1..19`.

### Exercises: Level 3

1. Build a **Console Music Player** menu (`P = Play`, `S = Stop`, `R = Reset`, `Q = Quit`) using `AudioSystem` and `Clip` with your own `.wav` audio file.
2. Upgrade `AlarmClock.java` to support a **Snooze** option (`+10 seconds`) when the alarm rings.

🎉 CONGRATULATIONS ! 🎉

[<< Day 19](../19_Day_File_handling/19_file_handling.md) | [Day 21 >>](../21_Day_Swing_windows_and_frames/21_swing_windows_and_frames.md)
