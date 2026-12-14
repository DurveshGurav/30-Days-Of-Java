<div align="center">
  <h1>30 Days Of Java: Day 21 - Java Swing Windows (<code>JFrame</code> & <code>JPanel</code>)</h1>
  <sub>Moving from console text to desktop GUI windows using AWT/Swing, layouts, buttons, and the Event Dispatch Thread.</sub>
</div>

[<< Day 20](../20_Day_Audio_timers_and_threads/20_audio_timers_and_threads.md) | [Day 22 >>](../22_Day_Custom_painting_and_sprites/22_custom_painting_and_sprites.md)

- [📘 Day 21](#-day-21)
  - [AWT vs. Swing](#awt-vs-swing)
  - [The Event Dispatch Thread (EDT)](#the-event-dispatch-thread-edt)
  - [Building a Window with `JFrame` & `JPanel`](#building-a-window-with-jframe--jpanel)
  - [Layout Managers (`BorderLayout`, `GridLayout`)](#layout-managers-borderlayout-gridlayout)
  - [Handling Button Clicks with `ActionListener`](#handling-button-clicks-with-actionlistener)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 21](#-exercises---day-21)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 21

## AWT vs. Swing

Java ships with two built-in desktop GUI toolkits—and zero external downloads are needed:

- **AWT (`java.awt.*`):** The original toolkit providing low-level `Color`, `Font`, `Graphics`, `Dimension`, layout managers, and input events (`KeyEvent`, `MouseEvent`).
- **Swing (`javax.swing.*`):** Built on top of AWT, providing modern lightweight components (`JFrame`, `JPanel`, `JLabel`, `JButton`, `Timer`) that look consistent across Windows, macOS, and Linux.

---

## The Event Dispatch Thread (EDT)

Swing components are not thread-safe, so GUI creation should always run on Swing's **Event Dispatch Thread** via `SwingUtilities.invokeLater`:

```java
SwingUtilities.invokeLater(() -> {
    // Create JFrame and components safely here
});
```

---

## Building a Window with `JFrame` & `JPanel`

Every Swing game follows the same clean shell pattern:

```java
JFrame frame = new JFrame("My Java Game");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setResizable(false);

JPanel gamePanel = new JPanel();
gamePanel.setPreferredSize(new Dimension(600, 600));
frame.add(gamePanel);

frame.pack();                      // Fits window around the 600x600 panel!
frame.setLocationRelativeTo(null); // Centers on screen
frame.setVisible(true);
```

Notice why `panel.setPreferredSize(...)` + `frame.pack()` is better than `frame.setSize(600, 600)`: `frame.setSize` includes the OS title bar and borders, stealing pixels from your game grid, whereas `pack()` guarantees the **inner canvas** is exactly `600x600`.

---

## Layout Managers (`BorderLayout`, `GridLayout`)

- **`BorderLayout`:** Divides a container into `NORTH`, `SOUTH`, `EAST`, `WEST`, and `CENTER`. Great for putting a scoreboard in `NORTH` and the game board in `CENTER` (used in Whac-A-Mole, Tic-Tac-Toe, and Sudoku!).
- **`GridLayout(rows, cols)`:** Splits a panel into an even matrix of equal-sized cells (used in `3x3` Whac-A-Mole and Tic-Tac-Toe boards).

---

## Handling Button Clicks with `ActionListener`

```java
JButton btn = new JButton("Start");
btn.setFocusable(false); // Prevents button from stealing keyboard focus later
btn.addActionListener(e -> System.out.println("Game started!"));
```

---

## Runnable Example

Compile and run [`FirstWindow.java`](./FirstWindow.java):

```shell
cd 21_Day_Swing_windows_and_frames
javac FirstWindow.java
java FirstWindow
```

---

🌕 Day 21 complete! You have built your first Java desktop GUI window.

## 💻 Exercises - Day 21

### Exercises: Level 1

1. Modify `FirstWindow.java` so the window is `600x400`, has a custom title, and displays a `Reset` button that resets the coin count to `0`.
2. Experiment with changing `centerPanel.setBackground(...)` using RGB colors (`new Color(r, g, b)`).

### Exercises: Level 2

1. Build a **Click Counter App** with `+1`, `-1`, and `Reset` buttons arranged in `BorderLayout.SOUTH` using a sub-panel.
2. Create a `3 x 3` `GridLayout` of 9 numbered `JButton`s where clicking any button updates a top `JLabel` with `"Clicked tile #<n>"`.

### Exercises: Level 3

1. Build a **Swing Cookie Clicker** where clicking the main button earns cookies, and a second button lets you spend 10 cookies to upgrade `+1 per click` to `+2 per click`.
2. Create a clean two-class template (`App.java` creating `JFrame` + `GamePanel.java extends JPanel`)—you will use this exact architecture for every game in Days 25–29.

🎉 CONGRATULATIONS ! 🎉

[<< Day 20](../20_Day_Audio_timers_and_threads/20_audio_timers_and_threads.md) | [Day 22 >>](../22_Day_Custom_painting_and_sprites/22_custom_painting_and_sprites.md)
