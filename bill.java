import java.util.*;
@FunctionalInterface
interface BillCalculator {
    double calculate(double amount);
}
public class bill {
    public static void main(String[] args) {
        List<Double> orders = Arrays.asList(250.0, 500.0, 1000.0, 150.0);
        BillCalculator gst = amt -> amt * 1.05;
        BillCalculator discount = amt -> amt * 0.90;
        BillCalculator delivery = amt -> (amt < 500) ? amt + 50 : amt;
        BillCalculator service = amt -> amt * 1.02;
        System.out.println("===== BILL DETAILS =====");
        for (double order : orders) {
            double finalAmount = service.calculate(
                                    delivery.calculate(
                                        discount.calculate(
       
       
       
       
                                            gst.calculate(order)
                                        )
                                    )
                                 );
            System.out.println("\nOriginal Amount : ₹" + order);
            System.out.println("Final Bill      : ₹" + String.format("%.2f", finalAmount));
            System.out.println("-------------------------");
        }
    }
}