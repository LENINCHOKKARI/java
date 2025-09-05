public class loops {
    public static void main(String[] args) {
        System.out.println("=== While Loop ===");
        int i = 1;
        while (i <= 5) {
            System.out.println("Count: " + i);
            i++;
        }

        System.out.println("\n=== For Loop ===");
        for (int j = 1; j <= 5; j++) {
            System.out.println("Number: " + j);
        }

        System.out.println("\n=== Do-While Loop ===");
        int k = 1;
        do {
            System.out.println("Value: " + k);
            k++;
        } while (k <= 3);

        System.out.println("\n=== Nested Loop ===");
        for (int x = 1; x <= 3; x++) {
            System.out.println("Outer loop: " + x);
            for (int y = 1; y <= 2; y++) {
                System.out.println("  Inner loop: " + y);
            }
        }

        System.out.println("\n=== Enhanced For Loop (For-Each) ===");
        String[] fruits = {"Apple", "Banana", "Orange", "Mango"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }
    }
}