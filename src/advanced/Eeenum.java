// enum EnumName {
//     CONSTANT1, CONSTANT2, CONSTANT3;
// }

// enum Day {
//     MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;
// }

// public class Eeenum {
//     public static void main(String[] args) {
//         Day today = Day.FRIDAY;
//         System.out.println("Today is: " + today);
//     }
// }
// enum Season {
//     WINTER("Cold"),
//     SPRING("Pleasant"),
//     SUMMER("Hot"),
//     FALL("Cool");

//     private final String description; // Field to store description

//     // Constructor
//     Season(String description) {
//         this.description = description;
//     }

//     // Getter method
//     public String getDescription() {
//         return description;
//     }
// }

// public class Eeenum {
//     public static void main(String[] args) {
//         for (Season season : Season.values()) {
//             System.out.println(season + ": " + season.getDescription());
//         }
//     }
// }
// enum TrafficLight {
//     RED, YELLOW, GREEN;
// }

// public class Eeenum {
//     public static void main(String[] args) {
//         TrafficLight light = TrafficLight.RED;

//         switch (light) {
//             case RED -> System.out.println("Stop");
//             case YELLOW -> System.out.println("Caution");
//             case GREEN -> System.out.println("Go");
//         }
//     }
// }
// enum Color {
//     RED, GREEN, BLUE;
// }

// public class Eeenum {
//     public static void main(String[] args) {
//         // values()
//         for (Color color : Color.values()) {
//             System.out.println(color + " is at index " + color.ordinal());
//         }

//         // valueOf()
//         Color myColor = Color.valueOf("GREEN");
//         System.out.println("My color is: " + myColor);
//     }
// }



// enum Operation {
//     ADD {
//         @Override
//         double calculate(double a, double b) {
//             return a + b;
//         }
//     },
//     SUBTRACT {
//         @Override
//         double calculate(double a, double b) {
//             return a - b;
//         }
//     },
//     MULTIPLY {
//         @Override
//         double calculate(double a, double b) {
//             return a * b;
//         }
//     },
//     DIVIDE {
//         @Override
//         double calculate(double a, double b) {
//             return a / b;
//         }
//     };

//     abstract double calculate(double a, double b);
// }

// public class Eeenum {
//     public static void main(String[] args) {
//         double result = Operation.ADD.calculate(10, 5);
//         System.out.println("Result: " + result);
//     }
// }


// enum Day {
//     MONDAY("Start of the work week"),
//     TUESDAY("Second work day"),
//     WEDNESDAY("Midweek"),
//     THURSDAY("Almost the weekend"),
//     FRIDAY("End of the work week"),
//     SATURDAY("Weekend!"),
//     SUNDAY("Rest day");

//     private final String description; // Field to hold the description

//     // Constructor
//     Day(String description) {
//         this.description = description;
//     }

//     // Getter method
//     public String getDescription() {
//         return description;
//     }
// }

// public class Eeenum {
//     public static void main(String[] args) {
//         for (Day day : Day.values()) {
//             System.out.println(day + ": " + day.getDescription());
//         }
//     }
// }

// enum Currency {
//     USD("United States Dollar", "$"),
//     EUR("Euro", "€"),
//     INR("Indian Rupee", "₹"),
//     JPY("Japanese Yen", "¥");

//     private final String name;
//     private final String symbol;

//     // Constructor
//     Currency(String name, String symbol) {
//         this.name = name;
//         this.symbol = symbol;
//     }

//     // Getters
//     public String getName() {
//         return name;
//     }

//     public String getSymbol() {
//         return symbol;
//     }
// }

// public class Eeenum {
//     public static void main(String[] args) {
//         for (Currency currency : Currency.values()) {
//             System.out.println(currency + ": " + currency.getName() + " (" + currency.getSymbol() + ")");
//         }
//     }
// }
