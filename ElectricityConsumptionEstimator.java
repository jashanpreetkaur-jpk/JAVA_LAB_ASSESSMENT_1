package DAY_6;

import java.util.Scanner;

public class ElectricityConsumptionEstimator {

    static double calculateBill(int units) {

        if (units <= 100) {
            return units * 5;
        } else if (units <= 300) {
            return (100 * 5) + ((units - 100) * 7);
        } else {
            return (100 * 5) + (200 * 7) + ((units - 300) * 10);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== ELECTRICITY BILL ESTIMATOR ==========");

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        double bill = calculateBill(units);

        System.out.println("\n========== BILL DETAILS ==========");
        System.out.println("Consumer Name : " + name);
        System.out.println("Units         : " + units);
        System.out.println("Electricity Bill : ₹" + bill);

        sc.close();
    }
}