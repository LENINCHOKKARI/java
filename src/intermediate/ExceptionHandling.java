import java.util.Scanner;

public class ExceptionHandling {
    
    public static void divideNumbers() throws ArithmeticException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        
        if (num2 == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        
        int result = num1 / num2;
        System.out.println("Result: " + result);
        scanner.close();
    }
    
    public static void arrayExample() {
        int[] numbers = {1, 2, 3, 4, 5};
        
        try {
            System.out.println("Accessing index 10: " + numbers[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Exception Handling Examples ===");
        
        // Try-catch example
        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        
        // Multiple catch blocks
        try {
            String str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("Null pointer exception caught");
        } catch (Exception e) {
            System.out.println("General exception caught");
        }
        
        // Finally block
        try {
            System.out.println("In try block");
        } catch (Exception e) {
            System.out.println("In catch block");
        } finally {
            System.out.println("Finally block always executes");
        }
        
        // Array exception example
        arrayExample();
        
        // Custom exception with throws
        try {
            divideNumbers();
        } catch (ArithmeticException e) {
            System.out.println("Custom exception caught: " + e.getMessage());
        }
    }
}