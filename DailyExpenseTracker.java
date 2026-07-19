package DAY_7;

import java.util.Scanner;

public class DailyExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] expense = new double[7];
        String[] days = {
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday",
                "Saturday",
                "Sunday"
        };

        double total = 0;

        System.out.println("========== DAILY EXPENSE TRACKER ==========");

        for (int i = 0; i < expense.length; i++) {
            System.out.print("Enter Expense for " + days[i] + ": ₹");
            expense[i] = sc.nextDouble();
            total += expense[i];
        }

        System.out.println("\n========== WEEKLY EXPENSE REPORT ==========");

        for (int i = 0; i < expense.length; i++) {
            System.out.println(days[i] + " : ₹" + expense[i]);
        }

        System.out.println("-------------------------------");
        System.out.println("Total Weekly Expense : ₹" + total);
        System.out.printf("Average Daily Expense : ₹%.2f\n", (total / 7));

        sc.close();
    }
}