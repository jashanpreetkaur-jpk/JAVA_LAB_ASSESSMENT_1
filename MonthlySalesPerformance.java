package DAY_8;

import java.util.Scanner;

public class MonthlySalesPerformance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] sales = new double[6];
        double total = 0;
        double highest;

        System.out.println("========== MONTHLY SALES PERFORMANCE ==========");

        for (int i = 0; i < sales.length; i++) {
            System.out.print("Enter Sales for Month " + (i + 1) + ": ₹");
            sales[i] = sc.nextDouble();
            total += sales[i];
        }

        highest = sales[0];

        for (int i = 1; i < sales.length; i++) {
            if (sales[i] > highest) {
                highest = sales[i];
            }
        }

        System.out.println("\n========== SALES REPORT ==========");

        for (int i = 0; i < sales.length; i++) {
            System.out.println("Month " + (i + 1) + " : ₹" + sales[i]);
        }

        System.out.println("Total Sales : ₹" + total);
        System.out.println("Highest Sales : ₹" + highest);
        System.out.printf("Average Sales : ₹%.2f\n", total / sales.length);

        sc.close();
    }
}