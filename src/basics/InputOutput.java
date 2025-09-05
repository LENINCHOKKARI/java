import java.util.Scanner;

public class InputOutput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Input/Output Examples ===");
        
        // Basic output
        System.out.println("This is println - adds new line");
        System.out.print("This is print - ");
        System.out.print("no new line\n");
        
        // Formatted output
        String name = "John";
        int age = 25;
        System.out.printf("Name: %s, Age: %d%n", name, age);
        
        // Taking input
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int userAge = scanner.nextInt();
        
        System.out.print("Enter your height (in meters): ");
        double height = scanner.nextDouble();
        
        // Display input
        System.out.println("\n=== Your Information ===");
        System.out.println("Name: " + userName);
        System.out.println("Age: " + userAge);
        System.out.println("Height: " + height + " meters");
        
        scanner.close();
    }
}