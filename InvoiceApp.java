import java.util.Scanner;

public class InvoiceApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter subtotal: ");
            double subtotal = sc.nextDouble();

            double discountPercent = (subtotal >= 100) ? 0.2 : 0.1;
            double discountAmount = subtotal * discountPercent;
            double invoiceTotal = subtotal - discountAmount;

            System.out.printf("Subtotal:        $%,.2f%n", subtotal);
            System.out.printf("Discount percent: %.0f%%%n", discountPercent * 100);
            System.out.printf("Discount amount: $%,.2f%n", discountAmount);
            System.out.printf("Invoice total:   $%,.2f%n%n", invoiceTotal);

            System.out.print("Continue? (y/n): ");
            choice = sc.next();
        }
        System.out.println("Bye!");
    }
}