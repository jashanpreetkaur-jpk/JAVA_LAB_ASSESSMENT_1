package DAY_3;

import java.util.Scanner;

public class CafeteriaReceiptGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== CAFETERIA RECEIPT ==========");

        System.out.print("Enter Item Name: ");
        String item = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        double total = price * quantity;

        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Item Name : " + item);
        System.out.println("Price     : ₹" + price);
        System.out.println("Quantity  : " + quantity);
        System.out.println("Total Bill: ₹" + total);

        sc.close();
    }
}