public class Calculator {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;
        int choice = 1;

        System.out.println("First number: " + a);
        System.out.println("Second number: " + b);
        System.out.println("Choice: " + choice);

        switch(choice) {

            case 1:
                System.out.println("Addition = " + (a + b));
                break;

            case 2:
                System.out.println("Subtraction = " + (a - b));
                break;

            case 3:
                System.out.println("Multiplication = " + (a * b));
                break;

            case 4:
                if(b != 0) {
                    System.out.println("Division = " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}