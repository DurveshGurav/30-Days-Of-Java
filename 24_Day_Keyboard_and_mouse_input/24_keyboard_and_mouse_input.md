<div align="center">
  <h1>30 Days Of Java: Day 24 - Keyboard, Mouse Input & AABB Collision</h1>
  <sub>Controlling players with <code>KeyListener</code> and <code>MouseListener</code>, and detecting hits with bounding boxes.</sub>
</div>

[<< Day 23](../23_Day_Game_loop_and_timers/23_game_loop_and_timers.md) | [Day 25 >>](../25_Day_Whac_a_mole_game/25_whac_a_mole_game.md)

- [📘 Day 24](#-day-24)
  - [Keyboard Input with `KeyListener`](#keyboard-input-with-keylistener)
    - [The Focus Gotcha (`setFocusable(true)`)](#the-focus-gotcha-setfocusabletrue)
  - [Mouse Input with `MouseListener` & `MouseAdapter`](#mouse-input-with-mouselistener--mouseadapter)
  - [AABB Collision Detection](#aabb-collision-detection)
  - [Tile Coordinate Math](#tile-coordinate-math)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 24](#-exercises---day-24)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 24

## Keyboard Input with `KeyListener`

To respond to arrow keys or `WASD`, your `JPanel` implements `KeyListener` and checks `e.getKeyCode()`:

```java
@Override
public void keyPressed(KeyEvent e) {
    if (e.getKeyCode() == KeyEvent.VK_UP) {
        // Move up
    }
}
```

### The Focus Gotcha (`setFocusable(true)`)

If your `KeyListener` ignores keystrokes, check these two lines:
1. Inside the panel constructor: `setFocusable(true);` and `addKeyListener(this);`
2. After `frame.setVisible(true);`: `panel.requestFocusInWindow();`

Also mark any `JButton`s on screen with `button.setFocusable(false)` so clicking a button doesn't steal keyboard focus away from your game board!

---

## Mouse Input with `MouseListener` & `MouseAdapter`

For mouse-driven games (Whac-A-Mole, Tic-Tac-Toe, Sudoku, Minesweeper):
- `JButton` components handle clicks directly via `ActionListener`.
- Custom `JPanel` canvases use `MouseAdapter` (an abstract helper so you only override `mousePressed(MouseEvent e)` instead of all 5 methods of `MouseListener`).
- Read coordinates via `e.getX()` and `e.getY()`.

---

## AABB Collision Detection

**Axis-Aligned Bounding Box (AABB)** collision checks whether two rectangles `(a.x, a.y, a.width, a.height)` and `(b.x, b.y, b.width, b.height)` overlap:

```java
boolean collision =
    a.x < b.x + b.width  &&
    a.x + a.width > b.x  &&
    a.y < b.y + b.height &&
    a.y + a.height > b.y;
```

You can write this formula directly (like we will in Pac-Man on Day 29) or use `java.awt.Rectangle.intersects(otherRect)`.

---

## Tile Coordinate Math

When a player clicks pixel `(mouseX, mouseY)` on a grid with `tileSize = 50`:

```java
int col = mouseX / tileSize;
int row = mouseY / tileSize;
```

That single formula powers Minesweeper, Chess, and custom level editors!

---

## Runnable Example

Compile and run [`InputArena.java`](./InputArena.java):

```shell
cd 24_Day_Keyboard_and_mouse_input
javac InputArena.java
java InputArena
```

---

🌕 Day 24 complete! You now have **all** the building blocks for real 2D games: Windows, `Graphics2D`, `Timer`, Input, and Collision. Days 25–29 put them all together!

## 💻 Exercises - Day 24

### Exercises: Level 1

1. In `InputArena.java`, press `R` to reset the score to `0` and move the player back to the center.
2. Add a second coin or hazard rectangle that subtracts `5` points if the player collides with it.

### Exercises: Level 2

1. **Diagonal Movement:** Track boolean flags `up, down, left, right` in `keyPressed`/`keyReleased` so holding `W + D` moves diagonally!
2. Draw a `12 x 9` tile grid (`50px` tiles) and highlight whichever tile the user clicks with `mousePressed` using `col = e.getX() / 50` and `row = e.getY() / 50`.

### Exercises: Level 3

1. Build a mini **Pong Paddle Test**: control a vertical paddle on the left with `W`/`S` and bounce a ball off it using AABB collision.
2. Add a `30-second` countdown `Timer` to `InputArena.java` that freezes movement and shows `"TIME'S UP! Final Score: ..."` when it hits `0`.

🎉 CONGRATULATIONS ! 🎉

[<< Day 23](../23_Day_Game_loop_and_timers/23_game_loop_and_timers.md) | [Day 25 >>](../25_Day_Whac_a_mole_game/25_whac_a_mole_game.md)
