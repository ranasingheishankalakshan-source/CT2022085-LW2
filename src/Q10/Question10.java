package Q10;
import java.util.Scanner;

public class Question10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter loan amount: ");
        double loanAmount = input.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double annualRate = input.nextDouble();

        System.out.print("Enter loan period (years): ");
        int loanPeriod = input.nextInt();

        double monthlyRate = annualRate / 100.0 / 12;
        int numberOfPayments = loanPeriod * 12;

        double monthlyPayment = (loanAmount * monthlyRate) / (1 - Math.pow(1 / (1 + monthlyRate), numberOfPayments));
        double totalPayment = monthlyPayment * numberOfPayments;

        System.out.println("Monthly Payment: " + monthlyPayment);
        System.out.println("Total Payment: " + totalPayment);
    }
}