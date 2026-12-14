/**
 * Day 14: Abstract Classes and Interfaces
 *
 * Compile: javac InterfacesDemo.java
 * Run:     java InterfacesDemo
 */
public class InterfacesDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0);
        Shape rect = new Rectangle(4.0, 6.0);

        circle.displayInfo();
        rect.displayInfo();

        System.out.println();

        Hawk hawk = new Hawk();
        Fish fish = new Fish();

        hawk.hunt();
        fish.flee();
        fish.hunt(); // Fish implements both Prey and Predator!
    }
}

// Abstract class: cannot be instantiated directly; mixes concrete + abstract methods
abstract class Shape {
    abstract double area();

    void displayInfo() {
        System.out.printf("%s area = %.2f%n", getClass().getSimpleName(), area());
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

// Interfaces define pure capability contracts
interface Prey {
    void flee();
}

interface Predator {
    void hunt();

    // Default method provides optional shared behavior in Java 8+
    default void stalk() {
        System.out.println("Quietly stalking...");
    }
}

class Hawk implements Predator {
    @Override
    public void hunt() {
        stalk();
        System.out.println("*The hawk swoops from above!*");
    }
}

class Fish implements Prey, Predator {
    @Override
    public void flee() {
        System.out.println("*The fish darts away from larger predators!*");
    }

    @Override
    public void hunt() {
        System.out.println("*The fish snaps up smaller minnows!*");
    }
}
