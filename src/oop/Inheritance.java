// Class containing basic arithmetic methods
class Calc {

    // Method to add two integers
    public int add(int n1, int n2) {
        return n1 + n2;
    }

    // Method to subtract two integers
    public int sub(int n1, int n2) {
        return n1 - n2;
    }
}

public class Inheritance {
    public static void main(String[] args) {
        // Creating an object of the Calc class
        Calc obj = new Calc();

        // Calling methods with correct arguments
        int r1 = obj.add(20, 30);
        int r2 = obj.sub(20, 30);

        // Printing the results
        System.out.println(r1 + " " + r2);
    }
}