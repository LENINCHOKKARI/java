import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class LambdaExpressions {
    public static void main(String[] args) {
        System.out.println("=== Lambda Expressions Examples ===");
        
        // Basic lambda expressions
        System.out.println("\n--- Basic Lambdas ---");
        
        // Runnable with lambda
        Runnable task = () -> System.out.println("Task executed!");
        task.run();
        
        // Function interface
        Function<Integer, Integer> square = x -> x * x;
        System.out.println("Square of 5: " + square.apply(5));
        
        // Predicate interface
        Predicate<String> isEmpty = s -> s.isEmpty();
        System.out.println("Is empty string empty? " + isEmpty.test(""));
        System.out.println("Is 'hello' empty? " + isEmpty.test("hello"));
        
        // Consumer interface
        Consumer<String> printer = s -> System.out.println("Printing: " + s);
        printer.accept("Hello Lambda");
        
        // Supplier interface
        Supplier<Double> randomSupplier = () -> Math.random();
        System.out.println("Random number: " + randomSupplier.get());
        
        // Lambda with collections
        System.out.println("\n--- Lambdas with Collections ---");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
        
        // forEach with lambda
        System.out.println("Names:");
        names.forEach(name -> System.out.println("- " + name));
        
        // Filtering with lambda
        List<String> longNames = names.stream()
            .filter(name -> name.length() > 4)
            .collect(Collectors.toList());
        System.out.println("Long names: " + longNames);
        
        // Mapping with lambda
        List<Integer> nameLengths = names.stream()
            .map(name -> name.length())
            .collect(Collectors.toList());
        System.out.println("Name lengths: " + nameLengths);
        
        // Sorting with lambda
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9);
        numbers.sort((a, b) -> a.compareTo(b));
        System.out.println("Sorted numbers: " + numbers);
        
        // Method references
        System.out.println("\n--- Method References ---");
        List<String> upperNames = names.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("Upper case names: " + upperNames);
        
        // Custom functional interface
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        
        System.out.println("5 + 3 = " + add.calculate(5, 3));
        System.out.println("5 * 3 = " + multiply.calculate(5, 3));
    }
}

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}