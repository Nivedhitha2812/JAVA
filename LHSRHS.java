public class LHSRHS {
    
    public static void main(String[] args) {
        System.out.println("=== LHS and RHS Examples ===\n");
        
        // Example 1: Simple Assignment
        int lhs1 = 10;  // LHS = RHS
        System.out.println("LHS = RHS");
        System.out.println("lhs1 = 10");
        System.out.println("LHS: lhs1, RHS: 10");
        System.out.println();
        
        // Example 2: Arithmetic Operation
        int a = 5;
        int b = 3;
        int lhs2 = a + b;  // LHS = RHS (a + b)
        System.out.println("lhs2 = a + b");
        System.out.println("LHS: lhs2, RHS: " + (a + b));
        System.out.println("Result: " + lhs2);
        System.out.println();
        
        // Example 3: String Concatenation
        String lhs3 = "Hello" + " " + "World";  // LHS = RHS
        System.out.println("lhs3 = \"Hello\" + \" \" + \"World\"");
        System.out.println("LHS: lhs3, RHS: Hello World");
        System.out.println("Result: " + lhs3);
        System.out.println();
        
        // Example 4: Expression
        int x = 8;
        int y = 2;
        int lhs4 = (x * y) + 10;  // LHS = RHS (expression)
        System.out.println("lhs4 = (x * y) + 10");
        System.out.println("LHS: lhs4, RHS: (8 * 2) + 10 = " + ((x * y) + 10));
        System.out.println("Result: " + lhs4);
    }
}
