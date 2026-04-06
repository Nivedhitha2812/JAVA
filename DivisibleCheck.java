public class DivisibleCheck {
    
    
    public static void checkDivisible(int num) {
        if (num % 3 == 0 && num % 5 == 0) {
            System.out.println(num + " -> swiz bus");
        } else if (num % 3 == 0) {
            System.out.println(num + " -> swiz");
        } else if (num % 5 == 0) {
            System.out.println(num + " -> bus");
        } else {
            System.out.println(num + " -> " + num);
        }
    }
    
    
    public static void checkRange(int start, int end) {
        for (int i = start; i <= end; i++) {
            checkDivisible(i);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Divisible by 3 (swiz) and 5 (bus) ===\n");
        
        
        System.out.println("Individual numbers:");
        checkDivisible(3);
        checkDivisible(5);
        checkDivisible(9);
        checkDivisible(15);
        checkDivisible(25);
        System.out.println();
        
        
        System.out.println("Range 1 to 30:");
        checkRange(1, 30);
        System.out.println();
        
                public class DivisibleCheckForLoop {
            
            public static void main(String[] args) {
                System.out.println("=== Divisible by 3 (swiz) and 5 (bus) using For Loop ===\n");
                
                // Using for loop to check numbers 1 to 30
                for (int i = 1; i <= 30; i++) {
                    if (i % 3 == 0 && i % 5 == 0) {
                        System.out.println(i + " -> swiz bus");
                    } else if (i % 3 == 0) {
                        System.out.println(i + " -> swiz");
                    } else if (i % 5 == 0) {
                        System.out.println(i + " -> bus");
                    } else {
                        System.out.println(i + " -> " + i);
                    }
                }
                
                System.out.println("\n=== Another Example: 1 to 50 ===\n");
                
                // Another for loop example with larger range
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
                    
                    // Print new line every 10 numbers
                    if (num % 10 == 0) {
                        System.out.println();
                    }
                }
            }
        }        public class DivisibleCheckForLoop {
            
            public static void main(String[] args) {
                System.out.println("=== Divisible by 3 (swiz) and 5 (bus) using For Loop ===\n");
                
                // Using for loop to check numbers 1 to 30
                for (int i = 1; i <= 30; i++) {
                    if (i % 3 == 0 && i % 5 == 0) {
                        System.out.println(i + " -> swiz bus");
                    } else if (i % 3 == 0) {
                        System.out.println(i + " -> swiz");
                    } else if (i % 5 == 0) {
                        System.out.println(i + " -> bus");
                    } else {
                        System.out.println(i + " -> " + i);
                    }
                }
                
                System.out.println("\n=== Another Example: 1 to 50 ===\n");
                
                // Another for loop example with larger range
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
                    
                    // Print new line every 10 numbers
                    if (num % 10 == 0) {
                        System.out.println();
                    }
                }
            }
        }
        System.out.println("Custom tests:");
        checkDivisible(45);  // divisible by both 3 and 5
        checkDivisible(18);  // divisible by 3
        checkDivisible(20);  // divisible by 5
        checkDivisible(7);   // divisible by neither
    }
}
