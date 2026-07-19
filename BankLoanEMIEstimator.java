package DAY_5;

import java.util.Scanner;

public class BankLoanEMIEstimator {

    static double calculateEMI(double principal, double rate, int years) {

        double monthlyRate = rate / (12 * 100);
        int months = years * 12;

        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);

        return emi;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== BANK LOAN EMI ESTIMATOR ==========");

        System.out.print("Enter Loan Amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Loan Duration (Years): ");
        int years = sc.nextInt();

        double emi = calculateEMI(principal, rate, years);

        System.out.printf("\nMonthly EMI : ₹%.2f\n", emi);

        sc.close();
    }
}