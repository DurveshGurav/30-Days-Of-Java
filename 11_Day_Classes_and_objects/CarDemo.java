/**
 * Day 11: Classes, Objects, Overloaded Constructors, 'this', and Array of Objects
 *
 * Compile: javac CarDemo.java
 * Run:     java CarDemo
 */
public class CarDemo {
    public static void main(String[] args) {
        // Creating objects with overloaded constructors
        Car car1 = new Car("Toyota", "Supra", 2024, "Red");
        Car car2 = new Car("Honda", "Civic");
        Car car3 = new Car();

        car1.drive();
        car2.drive();
        car3.brake();

        // Array of objects
        Car[] garage = {car1, car2, car3};
        System.out.println("\n=== GARAGE INVENTORY ===");
        for (Car car : garage) {
            System.out.println(car.year + " " + car.color + " " + car.make + " " + car.model);
        }
    }
}

class Car {
    String make;
    String model;
    int year;
    String color;

    // Default constructor
    Car() {
        this("Unknown", "Prototype", 2025, "Silver");
    }

    // Two-parameter overloaded constructor
    Car(String make, String model) {
        this(make, model, 2024, "Black");
    }

    // Full parameterized constructor using 'this' to disambiguate fields
    Car(String make, String model, int year, String color) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
    }

    void drive() {
        System.out.println("You drive the " + color + " " + make + " " + model + ".");
    }

    void brake() {
        System.out.println("You step on the brakes of the " + model + ".");
    }
}
