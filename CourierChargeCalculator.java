package DAY_6;

import java.util.Scanner;

public class CourierChargeCalculator {

    static double calculateCharge(double weight) {

        if (weight <= 1) {
            return 50;
        } else if (weight <= 5) {
            return 100;
        } else if (weight <= 10) {
            return 200;
        } else {
            return 300;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== COURIER CHARGE CALCULATOR ==========");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Parcel Weight (kg): ");
        double weight = sc.nextDouble();

        double charge = calculateCharge(weight);

        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Customer Name : " + name);
        System.out.println("Weight        : " + weight + " kg");
        System.out.println("Courier Charge: ₹" + charge);

        sc.close();
    }
}