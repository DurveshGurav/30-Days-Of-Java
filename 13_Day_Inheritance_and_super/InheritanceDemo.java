/**
 * Day 13: Inheritance, super keyword, Constructor Chaining, and Method Overriding
 *
 * Compile: javac InheritanceDemo.java
 * Run:     java InheritanceDemo
 */
public class InheritanceDemo {
    public static void main(String[] args) {
        Dog dog = new Dog("Rex", 4, "German Shepherd");
        Cat cat = new Cat("Luna", 2, true);

        dog.eat();   // Inherited from Animal
        dog.speak(); // Overridden in Dog
        dog.fetch(); // Specific to Dog

        System.out.println();

        cat.eat();
        cat.speak(); // Overridden in Cat
    }
}

class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void speak() {
        System.out.println(name + " makes a generic sound.");
    }
}

class Dog extends Animal {
    private final String breed;

    public Dog(String name, int age, String breed) {
        super(name, age); // Calls Animal constructor first
        this.breed = breed;
    }

    @Override
    public void speak() {
        super.speak(); // Optional: invoke parent implementation first
        System.out.println(name + " (" + breed + ") barks: Woof!");
    }

    public void fetch() {
        System.out.println(name + " fetches the ball!");
    }
}

class Cat extends Animal {
    private final boolean indoorOnly;

    public Cat(String name, int age, boolean indoorOnly) {
        super(name, age);
        this.indoorOnly = indoorOnly;
    }

    @Override
    public void speak() {
        System.out.println(name + " (indoor=" + indoorOnly + ") meows: Meow!");
    }
}
