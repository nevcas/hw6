import java.text.NumberFormat;
import java.util.Scanner;

public class FutureValueApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter monthly investment: ");
            double monthlyInvestment = sc.nextDouble();

            System.out.print("Enter yearly interest rate: ");
            double yearlyInterestRate = sc.nextDouble();

            System.out.print("Enter number of years: ");
            int years = sc.nextInt();

            double futureValue = calculateFutureValue(monthlyInvestment, yearlyInterestRate, years);

            NumberFormat cf = NumberFormat.getCurrencyInstance();
            System.out.println("\nFuture value: " + cf.format(futureValue));

            System.out.print("\nContinue? (y/n): ");
            choice = sc.next();
        }
        System.out.println("Bye!");
    }

    public static double calculateFutureValue(double monthlyInvestment, 
            double yearlyInterestRate, int years) {
        
        System.out.println("TRACE: Starting calculateFutureValue...");
        double monthlyInterestRate = yearlyInterestRate / 100 / 12;
        int months = years * 12;

        System.out.println("TRACE: monthlyInvestment=" + monthlyInvestment 
            + ", monthlyRate=" + monthlyInterestRate + ", months=" + months);

        double futureValue = 0.0;
        for (int i = 1; i <= months; i++) {
            futureValue = (futureValue + monthlyInvestment) * (1 + monthlyInterestRate);
        }
        
        System.out.println("TRACE: Final futureValue=" + futureValue);
        return futureValue;
    }
}