public class SimpleCalculator {
    
    public static void main(String[] args) {
        // Simple Calculator
        int a = 10;
        int b = 5;
        
        System.out.println("=== Simple Calculator ===");
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        System.out.println();
        
        System.out.println("Addition: " + a + " + " + b + " = " + (a + b));
        System.out.println("Subtraction: " + a + " - " + b + " = " + (a - b));
        System.out.println("Multiplication: " + a + " * " + b + " = " + (a * b));
        System.out.println("Division: " + a + " / " + b + " = " + (a / b));
        System.out.println("Modulus: " + a + " % " + b + " = " + (a % b));
    }
}
