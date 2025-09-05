import java.util.*;

public class Collections {
    public static void main(String[] args) {
        System.out.println("=== Collections Examples ===");
        
        // ArrayList
        System.out.println("\n--- ArrayList ---");
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        System.out.println("ArrayList: " + fruits);
        System.out.println("First fruit: " + fruits.get(0));
        
        // LinkedList
        System.out.println("\n--- LinkedList ---");
        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.addFirst(5);
        numbers.addLast(30);
        System.out.println("LinkedList: " + numbers);
        
        // HashSet
        System.out.println("\n--- HashSet ---");
        HashSet<String> colors = new HashSet<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Red"); // Duplicate - won't be added
        System.out.println("HashSet: " + colors);
        
        // HashMap
        System.out.println("\n--- HashMap ---");
        HashMap<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 35);
        System.out.println("HashMap: " + ages);
        System.out.println("Alice's age: " + ages.get("Alice"));
        
        // Iterating through collections
        System.out.println("\n--- Iteration ---");
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }
        
        // Using Iterator
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            System.out.println("Number: " + it.next());
        }
        
        // Collection methods
        System.out.println("\n--- Collection Methods ---");
        System.out.println("Fruits size: " + fruits.size());
        System.out.println("Contains Apple: " + fruits.contains("Apple"));
        fruits.remove("Banana");
        System.out.println("After removing Banana: " + fruits);
    }
}