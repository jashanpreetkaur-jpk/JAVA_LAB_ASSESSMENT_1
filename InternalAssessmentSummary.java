package DAY_9;

import java.util.Scanner;

public class InternalAssessmentSummary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] marks = new int[3][3];
        String[] tests = {"IA-1", "IA-2", "Assignment"};

        System.out.println("========== INTERNAL ASSESSMENT SUMMARY ==========");

        for (int i = 0; i < 3; i++) {
            System.out.println("\nEnter Marks for Student " + (i + 1));

            for (int j = 0; j < 3; j++) {
                System.out.print(tests[j] + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n========== RESULT ==========");

        for (int i = 0; i < 3; i++) {

            int total = 0;

            System.out.print("Student " + (i + 1) + " : ");

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = total / 3.0;

            System.out.println("Total = " + total + ", Average = " + average);
        }

        sc.close();
    }
}