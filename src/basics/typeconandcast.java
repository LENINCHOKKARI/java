public class typeconandcast {
    public static void main(String[] args) {
        int a = 257;
        byte k = (byte) a;

        System.out.println("Original integer value: " + a);
        System.out.println("After casting to byte: " + k);

        // Another example of casting
        int b = 130;
        byte m = (byte) b;
        System.out.println("Casting 130 to byte: " + m);

        //type promotion
        byte l = 10;
        byte n = 30;
        int result = l * n;
        System.out.println(result);

    }
}
