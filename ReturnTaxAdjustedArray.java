package DAY_8;

import java.util.Scanner;

public class ReturnTaxAdjustedArray {

    static double[] calculateTax(double[] prices) {

        double[] finalPrice = new double[prices.length];

        for (int i = 0; i < prices.length; i++) {
            finalPrice[i] = prices[i] + (prices[i] * 0.18);
        }

        return finalPrice;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] prices = new double[5];

        System.out.println("========== TAX ADJUSTED PRICE CALCULATOR ==========");

        for (int i = 0; i < prices.length; i++) {
            System.out.print("Enter Price " + (i + 1) + ": ₹");
            prices[i] = sc.nextDouble();
        }

        double[] finalPrices = calculateTax(prices);

        System.out.println("\n========== FINAL PRICES (INCLUDING 18% GST) ==========");

        for (int i = 0; i < finalPrices.length; i++) {
            System.out.printf("Product %d : ₹%.2f\n", (i + 1), finalPrices[i]);
        }

        sc.close();
    }
}