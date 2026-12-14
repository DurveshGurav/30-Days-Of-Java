<div align="center">
  <h1>30 Days Of Java: Day 22 - Custom Painting & Sprites (<code>Graphics2D</code>)</h1>
  <sub>Drawing shapes, tile grids, text, procedural sprites, and images on a <code>JPanel</code> canvas.</sub>
</div>

[<< Day 21](../21_Day_Swing_windows_and_frames/21_swing_windows_and_frames.md) | [Day 23 >>](../23_Day_Game_loop_and_timers/23_game_loop_and_timers.md)

- [📘 Day 22](#-day-22)
  - [Understanding the 2D Coordinate System](#understanding-the-2d-coordinate-system)
  - [Overriding `paintComponent(Graphics g)`](#overriding-paintcomponentgraphics-g)
  - [`Graphics2D` Drawing Primitives](#graphics2d-drawing-primitives)
  - [Loading Image Sprites vs. Procedural Drawing](#loading-image-sprites-vs-procedural-drawing)
  - [Runnable Example](#runnable-example)
  - [💻 Exercises - Day 22](#-exercises---day-22)
    - [Exercises: Level 1](#exercises-level-1)
    - [Exercises: Level 2](#exercises-level-2)
    - [Exercises: Level 3](#exercises-level-3)

# 📘 Day 22

## Understanding the 2D Coordinate System

In Java 2D graphics (and almost all 2D game engines):
- **`(0, 0)`** is the **top-left corner** of the panel.
- **`x` increases** moving **right**.
- **`y` increases** moving **down** (not up!).

If a tile is `25px` wide, column `col` and row `row` sit at pixel `(col * 25, row * 25)`.

---

## Overriding `paintComponent(Graphics g)`

To draw custom graphics in Swing, extend `JPanel` and override `paintComponent(Graphics g)`:

```java
@Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g); // Crucial! Clears the previous frame
    Graphics2D g2 = (Graphics2D) g;
    // Draw shapes here
}
```

Never call `paintComponent` directly—call **`repaint()`** instead, and Swing schedules a clean redraw on the EDT.

---

## `Graphics2D` Drawing Primitives

Casting `Graphics` to `Graphics2D` unlocks anti-aliasing and crisp drawing methods:

| Method | What It Draws |
|---|---|
| `g2.setColor(Color.GREEN)` | Sets active brush color |
| `g2.fillRect(x, y, w, h)` | Filled rectangle (Snake segments, walls) |
| `g2.drawRect(x, y, w, h)` | Outlined rectangle (grid cells) |
| `g2.fillOval(x, y, w, h)` | Filled circle/ellipse (pellets, balls) |
| `g2.fillArc(x, y, w, h, startAngle, arcAngle)` | Pie wedge (Pac-Man!) |
| `g2.drawLine(x1, y1, x2, y2)` | Line segment (Sudoku/Tic-Tac-Toe borders) |
| `g2.drawString(text, x, y)` | Text rendered at baseline `(x, y)` |

---

## Loading Image Sprites vs. Procedural Drawing

When loading external PNG sprites in a game project:

```java
Image sprite = new ImageIcon(getClass().getResource("./pacmanRight.png")).getImage();
g2.drawImage(sprite, x, y, width, height, null);
```

In this repo's games (Days 25–29), we draw crisp sprites **procedurally with `Graphics2D`** so every game compiles and runs immediately with zero missing image files!

---

## Runnable Example

Compile and run [`GraphicsPlayground.java`](./GraphicsPlayground.java):

```shell
cd 22_Day_Custom_painting_and_sprites
javac GraphicsPlayground.java
java GraphicsPlayground
```

---

🌕 Day 22 complete! You can now render custom 2D worlds on screen.

## 💻 Exercises - Day 22

### Exercises: Level 1

1. Change the background of `GraphicsPlayground.java` and add a **Blue Ghost** and a **Pink Ghost** by calling `drawGhost(...)`.
2. Draw a `3D`-styled snake head (`fill3DRect` or `fillRoundRect`) with two small white eyes.

### Exercises: Level 2

1. Draw a full `8 x 8` **Chessboard** using nested `for` loops alternating light and dark squares whenever `(row + col) % 2 == 0`.
2. Draw a **Target Bullseye** using concentric `fillOval` circles centered at `(width / 2, height / 2)`.

### Exercises: Level 3

1. Draw a **Mini 9x9 Sudoku Grid** where normal cell lines are `1px` thin and every 3rd line is `3px` thick (`g2.setStroke(new BasicStroke(3))`).
2. Write a helper `drawCenteredString(Graphics2D g2, String text, int width, int y)` using `FontMetrics` to center `"GAME OVER"` horizontally on any canvas width.

🎉 CONGRATULATIONS ! 🎉

[<< Day 21](../21_Day_Swing_windows_and_frames/21_swing_windows_and_frames.md) | [Day 23 >>](../23_Day_Game_loop_and_timers/23_game_loop_and_timers.md)
