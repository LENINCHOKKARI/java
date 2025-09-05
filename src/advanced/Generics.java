import java.util.*;

// Generic class
class Box<T> {
    private T content;
    
    public void setContent(T content) {
        this.content = content;
    }
    
    public T getContent() {
        return content;
    }
}

// Generic method
class Utility {
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    public static <T extends Comparable<T>> T findMax(T[] array) {
        T max = array[0];
        for (T element : array) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }
}

// Bounded generic class
class NumberBox<T extends Number> {
    private T number;
    
    public NumberBox(T number) {
        this.number = number;
    }
    
    public double getDoubleValue() {
        return number.doubleValue();
    }
}

public class Generics {
    public static void main(String[] args) {
        System.out.println("=== Generics Examples ===");
        
        // Generic class usage
        Box<String> stringBox = new Box<>();
        stringBox.setContent("Hello Generics");
        System.out.println("String box: " + stringBox.getContent());
        
        Box<Integer> intBox = new Box<>();
        intBox.setContent(42);
        System.out.println("Integer box: " + intBox.getContent());
        
        // Generic method usage
        String[] names = {"Alice", "Bob", "Charlie"};
        System.out.println("Before swap: " + Arrays.toString(names));
        Utility.swap(names, 0, 2);
        System.out.println("After swap: " + Arrays.toString(names));
        
        Integer[] numbers = {5, 2, 8, 1, 9};
        System.out.println("Max number: " + Utility.findMax(numbers));
        
        // Bounded generics
        NumberBox<Integer> intNumberBox = new NumberBox<>(100);
        NumberBox<Double> doubleNumberBox = new NumberBox<>(3.14);
        
        System.out.println("Int as double: " + intNumberBox.getDoubleValue());
        System.out.println("Double value: " + doubleNumberBox.getDoubleValue());
        
        // Wildcards
        List<? extends Number> numberList = Arrays.asList(1, 2, 3, 4.5, 6.7);
        System.out.println("Number list: " + numberList);
    }
}