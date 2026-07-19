package DAY_7;

import java.util.Scanner;

public class FiveSubjectMarksDashboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int total = 0;

        System.out.println("========== FIVE SUBJECT MARKS DASHBOARD ==========");

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter Marks of Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        double percentage = total / 5.0;

        System.out.println("\n========== RESULT ==========");

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + " : " + marks[i]);
        }

        System.out.println("Total Marks : " + total);
        System.out.printf("Percentage  : %.2f%%\n", percentage);

        sc.close();
    }
}