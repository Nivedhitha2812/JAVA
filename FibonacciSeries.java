public class FibonacciSeries {
    
    // Method to print fibonacci series using for loop
    public static void printFibonacciForLoop(int n) {
        System.out.println("Fibonacci Series (first " + n + " numbers) using For Loop:");
        
        if (n >= 1) {
            int a = 0, b = 1;
            System.out.print(a + " ");
            
            for (int i = 1; i < n; i++) {
                System.out.print(b + " ");
                int temp = a + b;
                a = b;
                b = temp;
            }
        }
        System.out.println();
    }
    
    // Method to print fibonacci series using while loop
    public static void printFibonacciWhileLoop(int n) {
        System.out.println("Fibonacci Series (first " + n + " numbers) using While Loop:");
        
        if (n >= 1) {
            int a = 0, b = 1;
            int count = 0;
            System.out.print(a + " ");
            
            while (count < n - 1) {
                System.out.print(b + " ");
                int temp = a + b;
                a = b;
                b = temp;
                count++;
            }
        }
        System.out.println();
    }
    
    // Method to get nth fibonacci number using recursion
    public static int getFibonacciRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return getFibonacciRecursive(n - 1) + getFibonacciRecursive(n - 2);
    }
    
    // Method to get nth fibonacci number using iteration (more efficient)
    public static int getFibonacciIterative(int n) {
        if (n <= 1) {
            return n;
        }
        
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }
    
    // Method to print fibonacci up to a certain limit
    public static void printFibonacciUpToLimit(int limit) {
        System.out.println("Fibonacci Series up to " + limit + ":");
        
        int a = 0, b = 1;
        System.out.print(a + " ");
        
        while (b <= limit) {
            System.out.print(b + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Fibonacci Series Program ===\n");
        
        // Using for loop
        printFibonacciForLoop(10);
        System.out.println();
        
        // Using while loop
        printFibonacciWhileLoop(12);
        System.out.println();
        
        // Get specific fibonacci numbers using iterative method
        System.out.println("Specific Fibonacci Numbers (using iteration):");
        for (int i = 0; i <= 10; i++) {
            System.out.println("F(" + i + ") = " + getFibonacciIterative(i));
        }
        System.out.println();
        
        // Print fibonacci up to a limit
        printFibonacciUpToLimit(100);
        System.out.println();
        
        printFibonacciUpToLimit(1000);
    }
}
