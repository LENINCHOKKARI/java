// abstract class Shape {
//     abstract void draw(); // Abstract method

//     void description() { // Concrete method
//         System.out.println("This is a shape.");
//     }
// }

// class Circle extends Shape {
//     void draw() {
//         System.out.println("Drawing a Circle.");
//     }
// }

// public class keywords {
//     public static void main(String[] args) {
//         Shape s = new Circle(); // Polymorphism
//         s.draw();
//         s.description();
//     }
// }

// Inner Classes in Java
// An inner class is a class defined within another class. Inner classes are associated with their enclosing class and can access its members (including private members). Java provides four types of inner classes:
// class Outer {
//     private String message = "Hello, Inner Class!";

//     class Inner {
//         void display() {
//             System.out.println(message); // Accessing outer class's private member
//         }
//     }
// }

// public class keywords {
//     public static void main(String[] args) {
//         Outer outer = new Outer();
//         Outer.Inner inner = outer.new Inner(); // Creating an instance of the inner class
//         inner.display();
//     }
// }
//     static class StaticNested {
//         void display() {
//             System.out.println(message); // Accessing static member of the outer class
//         }
//     }
// }

// public class keywords {
//     public static void main(String[] args) {
//         Outer.StaticNested nested = new Outer.StaticNested(); // Directly create an instance
//         nested.display();
//     }
// }


// class Outer {
//     void outerMethod() {
//         String localMessage = "Hello, Local Inner Class!";
        
//         class LocalInner {
//             void display() {
//                 System.out.println(localMessage); // Accessing local variable
//             }
//         }

//         LocalInner localInner = new LocalInner();
//         localInner.display();
//     }
// }

// public class keywords {
//     public static void main(String[] args) {
//         Outer outer = new Outer();
//         outer.outerMethod();
//     }
// }


// interface Greeting {
//     void sayHello();
// }

// public class keywords {
//     public static void main(String[] args) {
//         Greeting greeting = new Greeting() { // Anonymous inner class
//             public void sayHello() {
//                 System.out.println("Hello, Anonymous Inner Class!");
//             }
//         };

//         greeting.sayHello();
//     }
// }