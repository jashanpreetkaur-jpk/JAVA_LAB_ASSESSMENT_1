package DAY_2;

import java.util.Scanner;

public class OnlineOrderBillCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== ONLINE ORDER BILL ==========");

        System.out.print("Enter Product Name: ");
        String product = sc.nextLine();

        System.out.print("Enter Price of One Product: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        double total = price * quantity;
        double gst = total * 0.18;
        double finalBill = total + gst;

        System.out.println("\n========== BILL ==========");
        System.out.println("Product Name : " + product);
        System.out.println("Price        : " + price);
        System.out.println("Quantity     : " + quantity);
        System.out.println("Subtotal     : " + total);
        System.out.println("GST (18%)    : " + gst);
        System.out.println("Final Bill   : " + finalBill);

        sc.close();
    }
}