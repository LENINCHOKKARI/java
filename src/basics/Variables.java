public class Variables {
    public static void main(String[] args) {
        // Primitive data types
        byte byteVar = 100;
        short shortVar = 1000;
        int intVar = 100000;
        long longVar = 100000L;
        
        float floatVar = 10.5f;
        double doubleVar = 20.99;
        
        char charVar = 'A';
        boolean boolVar = true;
        
        // String (reference type)
        String stringVar = "Hello Java";
        
        System.out.println("=== Variable Examples ===");
        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + boolVar);
        System.out.println("String: " + stringVar);
        
        // Variable scope example
        {
            int localVar = 50;
            System.out.println("Local variable: " + localVar);
        }
        // localVar is not accessible here
    }
}