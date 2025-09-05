public class Methods {
    
    // Method with no parameters and no return value
    public static void greet() {
        System.out.println("Hello from greet method!");
    }
    
    // Method with parameters and return value
    public static int add(int a, int b) {
        return a + b;
    }
    
    // Method with multiple parameters
    public static double calculateArea(double length, double width) {
        return length * width;
    }
    
    // Method overloading - same name, different parameters
    public static int multiply(int a, int b) {
        return a * b;
    }
    
    public static double multiply(double a, double b) {
        return a * b;
    }
    
    // Recursive method
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Method Examples ===");
        
        // Calling methods
        greet();
        
        int sum = add(10, 20);
        System.out.println("Sum: " + sum);
        
        double area = calculateArea(5.5, 3.2);
        System.out.println("Area: " + area);
        
        // Method overloading
        System.out.println("Int multiply: " + multiply(4, 5));
        System.out.println("Double multiply: " + multiply(4.5, 2.3));
        
        // Recursive method
        System.out.println("Factorial of 5: " + factorial(5));
    }
}