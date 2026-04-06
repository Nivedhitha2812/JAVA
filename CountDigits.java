public class CountDigits {
    
    // Method to count total number of digits
    public static int countTotalDigits(int num) {
        if (num == 0) {
            return 1;
        }
        
        num = Math.abs(num); // Handle negative numbers
        int count = 0;
        
        while (num > 0) {
            count++;
            num /= 10;
        }
        
        return count;
    }
    
    // Method to count a specific digit in a number
    public static int countSpecificDigit(int num, int digit) {
        num = Math.abs(num); // Handle negative numbers
        int count = 0;
        
        while (num > 0) {
            int lastDigit = num % 10;
            if (lastDigit == digit) {
                count++;
            }
            num /= 10;
        }
        
        return count;
    }
    
    // Method to count even digits
    public static int countEvenDigits(int num) {
        num = Math.abs(num);
        int count = 0;
        
        while (num > 0) {
            int digit = num % 10;
            if (digit % 2 == 0) {
                count++;
            }
            num /= 10;
        }
        
        return count;
    }
    
    // Method to count odd digits
    public static int countOddDigits(int num) {
        num = Math.abs(num);
        int count = 0;
        
        while (num > 0) {
            int digit = num % 10;
            if (digit % 2 != 0) {
                count++;
            }
            num /= 10;
        }
        
        return count;
    }
    
    // Method to count using String conversion
    public static int countDigitsUsingString(int num) {
        String str = String.valueOf(Math.abs(num));
        return str.length();
    }
    
    // Method to count using for loop with String
    public static int countSpecificDigitUsingString(String number, char digit) {
        int count = 0;
        
        for (int i = 0; i < number.length(); i++) {
            if (number.charAt(i) == digit) {
                count++;
            }
        }
        
        return count;
    }
    
    // Method to display digit frequency
    public static void displayDigitFrequency(int num) {
        num = Math.abs(num);
        int[] frequency = new int[10]; // Array to store frequency of digits 0-9
        
        while (num > 0) {
            int digit = num % 10;
            frequency[digit]++;
            num /= 10;
        }
        
        System.out.println("Digit Frequency for " + Math.abs(num) + ":");
        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " appears " + frequency[i] + " time(s)");
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Count Digits in Numbers ===\n");
        
        int[] numbers = {12345, 100, 9999, 505, 7, 456789, 1000000};
        
        // Count total digits
        System.out.println("1. Total Number of Digits:");
        for (int num : numbers) {
            System.out.println(num + " has " + countTotalDigits(num) + " digit(s)");
        }
        System.out.println();
        
        // Count specific digit
        System.out.println("2. Count Specific Digit (e.g., digit '5'):");
        for (int num : numbers) {
            System.out.println("Digit 5 appears " + countSpecificDigit(num, 5) + " time(s) in " + num);
        }
        System.out.println();
        
        // Count even digits
        System.out.println("3. Count Even Digits:");
        for (int num : numbers) {
            System.out.println(num + " has " + countEvenDigits(num) + " even digit(s)");
        }
        System.out.println();
        
        // Count odd digits
        System.out.println("4. Count Odd Digits:");
        for (int num : numbers) {
            System.out.println(num + " has " + countOddDigits(num) + " odd digit(s)");
        }
        System.out.println();
        
        // Count using String method
        System.out.println("5. Count Digits using String:");
        int testNum = 987654;
        System.out.println(testNum + " has " + countDigitsUsingString(testNum) + " digit(s)");
        System.out.println();
        
        // Count specific digit using String
        System.out.println("6. Count Specific Digit in String (e.g., '5' in '555123555'):");
        String numStr = "555123555";
        System.out.println("Digit '5' appears " + countSpecificDigitUsingString(numStr, '5') + " time(s)");
        System.out.println();
        
        // Display digit frequency
        System.out.println("7. Digit Frequency:");
        displayDigitFrequency(1234512345);
    }
}
