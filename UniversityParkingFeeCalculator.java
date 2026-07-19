package DAY_4;

import java.util.Scanner;

public class UniversityParkingFeeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== UNIVERSITY PARKING FEE CALCULATOR ==========");

        System.out.print("Enter Vehicle Type (Bike/Car): ");
        String vehicle = sc.nextLine();

        System.out.print("Enter Parking Hours: ");
        int hours = sc.nextInt();

        double fee;

        if (vehicle.equalsIgnoreCase("Bike")) {
            fee = hours * 20;
        } else if (vehicle.equalsIgnoreCase("Car")) {
            fee = hours * 50;
        } else {
            System.out.println("Invalid Vehicle Type!");
            sc.close();
            return;
        }

        System.out.println("\n========== PARKING RECEIPT ==========");
        System.out.println("Vehicle Type : " + vehicle);
        System.out.println("Hours Parked : " + hours);
        System.out.println("Parking Fee  : ₹" + fee);

        sc.close();
    }
}