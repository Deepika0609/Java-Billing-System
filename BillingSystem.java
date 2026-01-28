import java.util.Scanner;

public class BillingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BillCalculator calculator = new BillCalculator();

        System.out.print("Enter Item Name: ");
        String itemName = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price per Item: ");
        double price = sc.nextDouble();

        double subTotal = calculator.calculateSubTotal(quantity, price);

        if (subTotal == 0) {
            System.out.println("Invalid input! Quantity and price must be greater than zero.");
        } else {
            double tax = calculator.calculateTax(subTotal);
            double total = calculator.calculateGrandTotal(quantity, price);

            System.out.println("--- BILL SUMMARY ---");
            System.out.println("Item: " + itemName);
            System.out.println("Quantity: " + quantity);
            System.out.println("Subtotal: Rs." + subTotal);
            System.out.println("Tax (18%): Rs." + tax);
            System.out.println("Grand Total: Rs." + total);
        }

        sc.close();
    }
}
