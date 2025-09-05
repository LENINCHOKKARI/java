import java.util.*;
import java.util.stream.*;

class Person {
    private String name;
    private int age;
    private String city;
    
    public Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCity() { return city; }
    
    @Override
    public String toString() {
        return name + " (" + age + ", " + city + ")";
    }
}

public class StreamAPI {
    public static void main(String[] args) {
        System.out.println("=== Stream API Examples ===");
        
        // Basic stream operations
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        System.out.println("\n--- Basic Operations ---");
        
        // Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        
        // Map to squares
        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squares: " + squares);
        
        // Reduce to sum
        int sum = numbers.stream()
            .reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum);
        
        // Find first element greater than 5
        Optional<Integer> firstGreaterThan5 = numbers.stream()
            .filter(n -> n > 5)
            .findFirst();
        System.out.println("First > 5: " + firstGreaterThan5.orElse(-1));
        
        // Complex example with Person objects
        System.out.println("\n--- Complex Operations ---");
        List<Person> people = Arrays.asList(
            new Person("Alice", 25, "New York"),
            new Person("Bob", 30, "London"),
            new Person("Charlie", 35, "New York"),
            new Person("David", 28, "Paris"),
            new Person("Eve", 32, "London")
        );
        
        // Filter people from New York
        List<Person> newYorkers = people.stream()
            .filter(p -> p.getCity().equals("New York"))
            .collect(Collectors.toList());
        System.out.println("New Yorkers: " + newYorkers);
        
        // Get names of people older than 30
        List<String> oldPeopleNames = people.stream()
            .filter(p -> p.getAge() > 30)
            .map(Person::getName)
            .collect(Collectors.toList());
        System.out.println("Names of people > 30: " + oldPeopleNames);
        
        // Group by city
        Map<String, List<Person>> peopleByCity = people.stream()
            .collect(Collectors.groupingBy(Person::getCity));
        System.out.println("People by city: " + peopleByCity);
        
        // Average age
        double averageAge = people.stream()
            .mapToInt(Person::getAge)
            .average()
            .orElse(0.0);
        System.out.println("Average age: " + averageAge);
        
        // Parallel streams
        System.out.println("\n--- Parallel Streams ---");
        long parallelSum = numbers.parallelStream()
            .mapToLong(n -> n * n)
            .sum();
        System.out.println("Parallel sum of squares: " + parallelSum);
        
        // Stream creation methods
        System.out.println("\n--- Stream Creation ---");
        
        // From range
        List<Integer> range = IntStream.range(1, 6)
            .boxed()
            .collect(Collectors.toList());
        System.out.println("Range 1-5: " + range);
        
        // Generate infinite stream (limited)
        List<Double> randomNumbers = Stream.generate(Math::random)
            .limit(5)
            .collect(Collectors.toList());
        System.out.println("Random numbers: " + randomNumbers);
        
        // Iterate
        List<Integer> powers = Stream.iterate(1, n -> n * 2)
            .limit(8)
            .collect(Collectors.toList());
        System.out.println("Powers of 2: " + powers);
    }
}