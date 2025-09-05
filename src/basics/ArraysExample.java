// import java.util.Arrays;

// public class ArraysExample {
//     public static void main(String[] args) {
//         String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};

//         // Print the first element of the array
//         System.out.println(cars[0]);

//         // Update the first element
//         cars[0] = "Opel";

//         // Print all elements of the array
//         System.out.println(Arrays.toString(cars));

//         // Print the length of the array
//         System.out.println(cars.length);
//     }
// }
// public class ArraysExample{
//     public static void main(String[] args) {
//         String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};

//         // Using a for loop to iterate through the array
//         for (int i = 0; i < cars.length; i++) {
//             System.out.println("Car " + (i + 1) + ": " + cars[i]);
//         }
//     }
// }

// public class ArraysExample {
//     public static void main(String[] args) {
//         int[] numbers = {3, 7, 2, 8, 5, 10};
//         int max = numbers[0];

//         // Using a for loop to find the largest element
//         for (int i = 1; i < numbers.length; i++) {
//             if (numbers[i] > max) {
//                 max = numbers[i];
//             }
//         }

//         System.out.println("Largest number: " + max);
//     }
// }

// public class ArraysExample {
//     public static void main(String[] args) {
//         int[][] matrix = {
//             {1, 2, 3},
//             {4, 5, 6},
//             {7, 8, 9}
//         };

//         // Using nested loops to print elements of a 2D array
//         for (int[] matrix1 : matrix) {
//             for (int j = 0; j < matrix1.length; j++) {
//                 System.out.print(matrix1[j] + " ");
//             }
//             System.out.println(); // Move to the next row
//         }
//     }
// }
// public class ArraysExample {

//     public static void main(String[] args) {
//         int num1[][] = new int[3][4];
//         int num2[][] = new int[3][4];

//         // Populate the arrays
//         for (int i = 0; i < 3; i++) {
//             for (int j = 0; j < 4; j++) {
//                 num1[i][j] = (int) (Math.random() * 50) * 2;     // Even numbers
//                 num2[i][j] = (int) (Math.random() * 50) * 2 + 1; // Odd numbers
//             }
//         }

//         // Print the first array (num1)
//         System.out.println("Matrix num1 (Even Numbers):");
//         for (int i = 0; i < 3; i++) {
//             for (int j = 0; j < 4; j++) {
//                 System.out.print(num1[i][j] + " ");
//             }
//             System.out.println(); // Move to the next row
//         }

//         // Print the second array (num2)
//         System.out.println("\nMatrix num2 (Odd Numbers):");
//         for (int i = 0; i < 3; i++) {
//             for (int j = 0; j < 4; j++) {
//                 System.out.print(num2[i][j] + " ");
//             }
//             System.out.println(); // Move to the next row
//         }
//     }
// }
////jagged array

// public class ArraysExample {
//     public static void main(String[] args) {
        
//         int nums [][] = new int [3] [];

//         nums[0] = new int [9];
//         nums[1] = new int [10];
//         nums[2] = new int [7];

//         for (int i =0; i < nums.length ; i++)
//         {

//             for(int j =0; j < nums[i].length ; j++)
//             {
//             nums[i][j] = (int)(Math.random()*10);

//             }
//         }


//             for(int n[]: nums){
//                 for(int m:n){
//                     System.err.print(m+ " ");
//                 }
//                 System.out.println();
//             }


        
//     }
// }
// public class ArraysExample {
//     public static void main(String[] args) {

//         // Define a 3D array
//         int num[][][] = new int[2][3][4]; // 2 blocks, 3 rows per block, 4 columns per row

//         // Populate the 3D array with random values
//         for (int i = 0; i < num.length; i++) { // Iterate through blocks
//             for (int j = 0; j < num[i].length; j++) { // Iterate through rows
//                 for (int k = 0; k < num[i][j].length; k++) { // Iterate through columns
//                     num[i][j][k] = (int) (Math.random() * 100); // Random number 0-99
//                 }
//             }
//         }

//         // Print the 3D array
//         System.out.println("3D Array:");
//         for (int i = 0; i < num.length; i++) {
//             System.out.println("Block " + (i + 1) + ":");
//             for (int j = 0; j < num[i].length; j++) {
//                 for (int k = 0; k < num[i][j].length; k++) {
//                     System.out.print(num[i][j][k] + " ");
//                 }
//                 System.out.println(); // Move to the next row
//             }
//             System.out.println(); // Separate blocks
//         }
//     }
// }
