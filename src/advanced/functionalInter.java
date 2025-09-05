// @FunctionalInterface
// interface Calculator {
//     int calculate(int a, int b);
// }
// public class functionalInter {
//     public static void main(String[] args) {
//         Calculator addition = (a, b) -> a + b;
//         System.out.println(addition.calculate(5, 3)); // Output: 8
//     }
// }


// Predicate<T>: Represents a condition (boolean test(T t)).
// Function<T, R>: Represents a function (R apply(T t)).
// Consumer<T>: Represents an operation with no return value (void accept(T t)).
// Supplier<T>: Supplies a value (T get()).

// import java.util.function.Predicate;

// public class functionalInter {
//     public static void main(String[] args) {
//         Predicate<Integer> isEven = number -> number % 2 == 0;
//         System.out.println(isEven.test(4)); // Output: true
//     }
// }
