public class mains{

    public static void main(String[] args) {

        second obj = new second();

        int sum = obj.add(10, 20);
        int product = obj.multiply(10, 20);

        System.out.println("Addition: " + sum);
        System.out.println("Multiplication: " + product);

    }
}