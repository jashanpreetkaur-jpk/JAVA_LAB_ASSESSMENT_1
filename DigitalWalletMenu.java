package DAY_4;

import java.util.Scanner;

public class DigitalWalletMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 5000;

        System.out.println("========== DIGITAL WALLET ==========");
        System.out.println("1. Check Balance");
        System.out.println("2. Add Money");
        System.out.println("3. Make Payment");

        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Available Balance : ₹" + balance);
                break;

            case 2:
                System.out.print("Enter Amount to Add: ₹");
                double add = sc.nextDouble();
                balance += add;
                System.out.println("Updated Balance : ₹" + balance);
                break;

            case 3:
                System.out.print("Enter Payment Amount: ₹");
                double pay = sc.nextDouble();

                if (pay <= balance) {
                    balance -= pay;
                    System.out.println("Payment Successful.");
                    System.out.println("Remaining Balance : ₹" + balance);
                } else {
                    System.out.println("Insufficient Balance!");
                }
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}