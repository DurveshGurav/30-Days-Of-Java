<div align="center">
  <h1>30 Days Of Java: Day 23 - Game Loop & Swing <code>Timer</code></h1>
  <sub>Animating 2D worlds smoothly with <code>javax.swing.Timer</code>, <code>ActionListener</code>, velocity updates, and frame pacing.</sub>
</div>

[<< Day 22](../22_Day_Custom_painting_and_sprites/22_custom_painting_and_sprites.md) | [Day 24 >>](../24_Day_Keyboard_and_mouse_input/24_keyboard_and_mouse_input.md)

- [📘 Day 23](#-day-23)
  - [What Is a Game Loop?](#what-is-a-game-loop)
  - [`javax.swing.Timer` vs. `java.util.Timer`](#javaxswingtimer-vs-javautiltimer)
  - [Implementing `ActionListener` (`update` + `repaint`)](#implementing-actionlistener-update--repaint)
  - [Choosing Frame Rates (60 FPS vs. Grid Ticks)](#choosing-frame-rates-60-fps-vs-grid-ticks)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 23](#-exercises---day-23)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 23

## What Is a Game Loop?

A video game is an illusion of continuous motion created by repeating two steps many times per second:

1. **Update state:** Move entities (`x += velocityX`), check collisions, update timers and scores.
2. **Render frame:** Call `repaint()` so `paintComponent` redraws the updated scene.

```text
Timer Tick ──▶ update() (move, collide, score) ──▶ repaint() ──▶ paintComponent(g)
     ▲                                                                   │
     └────────────────────────── every N ms ─────────────────────────────┘
```

---

## `javax.swing.Timer` vs. `java.util.Timer`

Always use **`javax.swing.Timer`** (not `java.util.Timer`) for Swing animations and games because `javax.swing.Timer` fires its `ActionEvent` directly on the **Event Dispatch Thread (EDT)**—preventing flickering and race conditions while painting!

---

## Implementing `ActionListener` (`update` + `repaint`)

```java
public class GamePanel extends JPanel implements ActionListener {
    Timer gameLoop = new Timer(16, this); // Fires actionPerformed every 16ms

    @Override
    public void actionPerformed(ActionEvent e) {
        update();  // Move sprites
        repaint(); // Redraw canvas
    }
}
```

You can also have **multiple Timers** at different speeds—for instance, in Whac-A-Mole (Day 25), one `Timer` spawns moles every `1000ms` while another ticks the game clock every `1000ms`.

---

## Choosing Frame Rates (60 FPS vs. Grid Ticks)

- **Smooth pixel movement (Pac-Man, Bouncing Ball):** `new Timer(16, this)` or `new Timer(20, this)` (~50–60 FPS) with small pixel velocities (`velocityX = 4`).
- **Tile-stepped movement (Snake):** `new Timer(100, this)` (10 ticks per second) where each tick advances the snake by one full `25px` tile!

---

## Runnable Example

Compile and run [`BouncingBallLoop.java`](./BouncingBallLoop.java):

```shell
cd 23_Day_Game_loop_and_timers
javac BouncingBallLoop.java
java BouncingBallLoop
```

---

🌕 Day 23 complete! Your Java canvases are now alive and moving.

## 💻 Exercises - Day 23

### Exercises: Level 1

1. Change `velocityX` and `velocityY` in `BouncingBallLoop.java` to see how speed affects motion, and change the ball's color every time it bounces off a wall.
2. Add a second `Timer` that updates a 1-second elapsed time counter displayed in the top-right corner.

### Exercises: Level 2

1. Simulate **gravity**: apply `velocityY += 1;` every tick so the ball arcs down and bounces off the floor with slight damping (`velocityY = -(int)(velocityY * 0.85)`).
2. Store **5 balls** in an `ArrayList<Ball>` (each with its own `x, y, vx, vy, color`) and animate all 5 simultaneously inside one `Timer` loop.

### Exercises: Level 3

1. Add a **Pause / Resume** `JButton` in `BorderLayout.SOUTH` that toggles `gameLoop.stop()` and `gameLoop.start()`.
2. Draw a **Scrolling Starfield** (30 stars moving left at 3 parallax speeds, wrapping back to `WIDTH` when `x < 0`).

🎉 CONGRATULATIONS ! 🎉

[<< Day 22](../22_Day_Custom_painting_and_sprites/22_custom_painting_and_sprites.md) | [Day 24 >>](../24_Day_Keyboard_and_mouse_input/24_keyboard_and_mouse_input.md)
