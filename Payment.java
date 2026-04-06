import java.util.Scanner;

public class Payment {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== FOOD MENU =====");
        System.out.println("1. Pizza - 200");
        System.out.println("2. Burger - 100");
        System.out.println("3. Pasta - 150");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        int amount = 0;

        if (choice == 1) {
            System.out.println("You ordered Pizza ");
            amount = 200;
        } 
        else if (choice == 2) {
            System.out.println("You ordered Burger ");
            amount = 100;
        } 
        else if (choice == 3) {
            System.out.println("You ordered Pasta ");
            amount = 150;
        } 
        else {
            System.out.println("Invalid choice ");
            return; // stop program
        }

        System.out.println("Total Amount: ₹" + amount);

        // Simple payment
        System.out.print("Pay now? (yes/no): ");
        String pay = sc.next();

        if (pay.equalsIgnoreCase("yes")) {
            System.out.println("Payment Successful ");
            System.out.println("Order Placed Successfully ");
        } else {
            System.out.println("Order Cancelled ");
        }

        sc.close();
    }
}