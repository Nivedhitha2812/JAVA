public class SimpleLCM {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
    public static void main(String[] args) {
        System.out.println("LCM of 12 and 18: " + lcm(12, 18));
        System.out.println("LCM of 16 and 26: " + lcm(16, 26));
        System.out.println("LCM of 20 and 30: " + lcm(20, 30));
    }
}
