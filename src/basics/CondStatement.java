

// public class CondStatement {

//     public static void main(String[] args) {
//        int x = 66;
//        int result = 0;

//         // if (x <= 10)
//         //   System.err.println("hello");
//         // else
//         // System.err.println("bye");
//         //?:
//         result = x%2==0 ? 10: 20;
//         System.out.println(result);




//     }
    
// }
// public class CondStatement {
//     public static void main(String[] args) {
//         int x = 3 ;

//         switch(x){
//             case 1 -> System.out.println("monday");
//             case 2 -> System.out.println("tuesday");
//             case 3 -> System.out.println("wednesday");
//             case 4 -> System.out.println("thursday");
//             case 5 -> System.out.println("friday");
//             case 6 -> System.out.println("saturday");
//             case 7 -> System.out.println("sunday");
//             default -> System.out.println("enter valid number");

//         }
//     } 
// }
import java.util.Scanner;

public class CondStatement {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user to enter a number
        System.out.print("Enter a number (1-7): ");
        int x = scanner.nextInt();

        // Close the scanner to prevent resource leak
        scanner.close();

        // Switch statement to print the corresponding day
        switch (x) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("enter a proper nuber");
        }
    }
}

