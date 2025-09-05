// interface Vehicle {
//     void start(); // Abstract method
//     void stop();  // Abstract method
// }
// class Car implements Vehicle {
//     public void start() {
//         System.out.println("Car is starting.");
//     }

//     public void stop() {
//         System.out.println("Car is stopping.");
//     }
// }
// public class Inter {
//     public static void main(String[] args) {
//         Vehicle myCar = new Car(); // Polymorphism
//         myCar.start();
//         myCar.stop();
//     }
// }

// interface Vehicle {
//     void start();
    
//     default void honk() {
//         System.out.println("Honking the horn!");
//     }
    
//     static void service() {
//         System.out.println("Vehicle service is due.");
//     }
// }

// class Car implements Vehicle {
//     public void start() {
//         System.out.println("Car is starting.");
//     }
// }

// public class Inter {
//     public static void main(String[] args) {
//         Vehicle myCar = new Car();
//         myCar.start();
//         myCar.honk();         // Calling the default method
//         Vehicle.service();    // Calling the static method
//     }
// }

// interface Flyable {
//     void fly();
// }

// interface Drivable {
//     void drive();
// }

// class FlyingCar implements Flyable, Drivable {
//     public void fly() {
//         System.out.println("Flying car is flying.");
//     }

//     public void drive() {
//         System.out.println("Flying car is driving.");
//     }
// }

// public class Inter {
//     public static void main(String[] args) {
//         FlyingCar fc = new FlyingCar();
//         fc.fly();
//         fc.drive();
//     }
// }

// @FunctionalInterface
// interface Greeting {
//     void sayHello(String name);
// }

// public class Inter {
//     public static void main(String[] args) {
//         Greeting greet = (name) -> System.out.println("Hello, " + name + "!");
//         greet.sayHello("Alice");
//     }
// }
