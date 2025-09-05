// Abstract class
abstract class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    // Abstract method - must be implemented by subclasses
    public abstract void makeSound();
    
    // Concrete method
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
}

// Concrete class extending abstract class
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        System.out.println("=== Abstraction Example ===");
        
        // Cannot instantiate abstract class
        // Animal animal = new Animal("Generic"); // This would cause error
        
        Dog dog = new Dog("Buddy");
        Cat cat = new Cat("Whiskers");
        
        dog.makeSound();
        dog.sleep();
        
        cat.makeSound();
        cat.sleep();
        
        // Polymorphism with abstract class
        Animal[] animals = {dog, cat};
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}