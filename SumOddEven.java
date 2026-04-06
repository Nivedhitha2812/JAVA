public class SumOddEven {
    public static void main(String[] args) {
        int sumOdd = 0;
        int sumEven = 0;
        int n = 50;
        
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sumEven += i;
            } else {
                sumOdd += i;
            }
        }
        
        System.out.println("Sum of odd numbers (1 to " + n + "): " + sumOdd);
        System.out.println("Sum of even numbers (1 to " + n + "): " + sumEven);
        System.out.println("Total sum: " + (sumOdd + sumEven));
    }
}  