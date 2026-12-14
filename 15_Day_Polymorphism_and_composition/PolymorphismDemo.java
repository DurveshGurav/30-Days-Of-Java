/**
 * Day 15: Runtime Polymorphism, Dynamic Method Dispatch, Composition & Aggregation
 *
 * Compile: javac PolymorphismDemo.java
 * Run:     java PolymorphismDemo
 */
public class PolymorphismDemo {
    public static void main(String[] args) {
        // Polymorphic array: parent/interface reference holding different concrete objects
        Vehicle[] fleet = {
            new SportsCar(new Engine("V8 Twin-Turbo")),
            new Motorcycle(new Engine("600cc Inline-4")),
            new Boat(new Engine("Outboard 250HP"))
        };

        System.out.println("=== FLEET ROLLOUT (RUNTIME POLYMORPHISM) ===");
        for (Vehicle v : fleet) {
            v.go(); // Dynamic method dispatch calls each subclass's own go()
        }

        // Aggregation example: Library holds references to existing Book objects
        Book b1 = new Book("Effective Java", 416);
        Book b2 = new Book("Clean Code", 464);
        Library library = new Library("City Tech Library", new Book[]{b1, b2});
        library.displayBooks();
    }
}

class Engine {
    private final String type;

    Engine(String type) {
        this.type = type;
    }

    String getType() {
        return type;
    }
}

abstract class Vehicle {
    // Composition: every Vehicle owns its Engine part
    protected final Engine engine;

    Vehicle(Engine engine) {
        this.engine = engine;
    }

    abstract void go();
}

class SportsCar extends Vehicle {
    SportsCar(Engine engine) { super(engine); }

    @Override
    void go() {
        System.out.println("SportsCar accelerates with " + engine.getType() + "!");
    }
}

class Motorcycle extends Vehicle {
    Motorcycle(Engine engine) { super(engine); }

    @Override
    void go() {
        System.out.println("Motorcycle weaves through traffic with " + engine.getType() + "!");
    }
}

class Boat extends Vehicle {
    Boat(Engine engine) { super(engine); }

    @Override
    void go() {
        System.out.println("Boat glides across the lake with " + engine.getType() + "!");
    }
}

class Book {
    private final String title;
    private final int pages;

    Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    String getSummary() {
        return title + " (" + pages + " pages)";
    }
}

class Library {
    private final String name;
    private final Book[] books; // Aggregation: Books can exist independently of Library

    Library(String name, Book[] books) {
        this.name = name;
        this.books = books;
    }

    void displayBooks() {
        System.out.println("\n=== " + name + " ===");
        for (Book b : books) {
            System.out.println("- " + b.getSummary());
        }
    }
}
