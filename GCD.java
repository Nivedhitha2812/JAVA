public class GCD {
    public static int findGCDIterative(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static int findGCDRecursive(int a, int b) {
        if (b == 0) {
            return a;
        }
        return findGCDRecursive(b, a % b);
    }
    public static int findGCDMultiple(int[] numbers) {
        int result = numbers[0];
        
        for (int i = 1; i < numbers.length; i++) {
            result = findGCDIterative(result, numbers[i]);
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("=== GCD of Numbers ===\n");
        int num1 = 16;
        int num2 = 26;
        System.out.println("GCD of " + num1 + " and " + num2 + ":");
        System.out.println("Using Iterative Method: " + findGCDIterative(num1, num2));
        System.out.println("Using Recursive Method: " + findGCDRecursive(num1, num2));
        System.out.println();
        System.out.println("More Examples:");
        System.out.println("GCD of 48 and 18: " + findGCDIterative(48, 18));
        System.out.println("GCD of 100 and 50: " + findGCDIterative(100, 50));
        System.out.println("GCD of 54 and 24: " + findGCDIterative(54, 24));
        System.out.println();
        System.out.println("GCD of multiple numbers (1, 16, 26):");
        int[] numbers = {1, 16, 26};
        System.out.println("GCD: " + findGCDMultiple(numbers));
    }
}
