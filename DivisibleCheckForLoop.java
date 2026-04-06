public class DivisibleCheckForLoop {
    
    public static void main(String[] args) {
        System.out.println("=== Divisible by 3 (swiz) and 5 (bus) using For Loop ===\n");
        
       
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i + " -> swiz bus");
            } else if (i % 3 == 0) {
                System.out.println(i + " -> swiz");
            } else if (i % 5 == 0) {
                System.out.println(i + " -> bus");
            } else {
                System.out.println(i + " -> " + i);                public class PrimeNumber {
                    
                    // Method to check if a number is prime
                    public static boolean isPrime(int num) {
                        // Numbers less than 2 are not prime
                        if (num < 2) {
                            return false;
                        }
                        
                        // Check for factors from 2 to sqrt(num)
                        for (int i = 2; i <= Math.sqrt(num); i++) {
                            if (num % i == 0) {
                                return false; // Found a factor, not prime
                            }
                        }
                        
                        return true; // No factors found, is prime
                    }
                    
                    // Method to print all prime numbers in a range
                    public static void printPrimesInRange(int start, int end) {
                        System.out.println("Prime numbers between " + start + " and " + end + ":");
                        for (int i = start; i <= end; i++) {
                            if (isPrime(i)) {
                                System.out.print(i + " ");
                            }
                        }
                        System.out.println();
                    }
                    
                    // Method to find first n prime numbers
                    public static void printFirstNPrimes(int n) {
                        System.out.println("First " + n + " prime numbers:");
                        int count = 0;
                        int num = 2; // Start checking from 2
                        
                        while (count < n) {
                            if (isPrime(num)) {
                                System.out.print(num + " ");
                                count++;
                            }
                            num++;
                        }
                        System.out.println();
                    }
                    
                    public static void main(String[] args) {
                        System.out.println("=== Prime Number Program ===\n");
                        
                        // Test individual numbers
                        System.out.println("Testing individual numbers:");
                        int[] testNumbers = {1, 2, 3, 4, 5, 7, 9, 11, 13, 15, 17, 19, 23};
                        
                        for (int num : testNumbers) {
                            System.out.println(num + " is " + (isPrime(num) ? "prime" : "not prime"));
                        }
                        
                        System.out.println();
                        
                        // Print primes in range
                        printPrimesInRange(1, 50);
                        System.out.println();
                        
                        printPrimesInRange(100, 150);
                        System.out.println();
                        
                        // Print first n primes
                        printFirstNPrimes(10);
                        System.out.println();
                        
                        printFirstNPrimes(20);
                    }
                }
            }
        }
        
        System.out.println("\n=== Another Example: 1 to 50 ===\n");
        
        
        for (int num = 1; num <= 50; num++) {
            if (num % 3 == 0 && num % 5 == 0) {
                System.out.print("swiz bus  ");
            } else if (num % 3 == 0) {
                System.out.print("swiz  ");
            } else if (num % 5 == 0) {
                System.out.print("bus  ");
            } else {
                System.out.print(num + "  ");
            }
            
           
            if (num % 10 == 0) {
                System.out.println();
            }
        }
    }
}
