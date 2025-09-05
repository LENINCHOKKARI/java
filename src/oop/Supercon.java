// Parent class (Superclass)
class Animal {
    String name;

    // Constructor of parent class with a parameter
    public Animal(String name) {
        this.name = name;
        System.out.println("Animal constructor called with name: " + name);
    }
}

// Child class (Subclass)
class Dog extends Animal {
    String breed;

    // Constructor of child class with two parameters
    public Dog(String name, String breed) {
        super(name);  // Call to the parent class constructor
        this.breed = breed;
        System.out.println("Dog constructor called with breed: " + breed);
    }

    // Method to display details
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
    }
}

public class Supercon {
    public static void main(String[] args) {
        // Creating an object of Dog class
        Dog myDog = new Dog("Buddy", "Golden Retriever");

        // Displaying dog info
        myDog.displayInfo();
    }
}
