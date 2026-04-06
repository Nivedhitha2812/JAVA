public class SimpleGCD {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        System.out.println("GCD of 16 and 26: " + gcd(16, 26));
        System.out.println("GCD of 48 and 18: " + gcd(48, 18));
        System.out.println("GCD of 100 and 50: " + gcd(100, 50));
    }
}
