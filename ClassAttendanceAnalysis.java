package DAY_8;

import java.util.Scanner;

public class ClassAttendanceAnalysis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[5];
        int total = 0;

        System.out.println("========== CLASS ATTENDANCE ANALYSIS ==========");

        for (int i = 0; i < attendance.length; i++) {
            System.out.print("Enter Attendance Percentage of Student " + (i + 1) + ": ");
            attendance[i] = sc.nextInt();
            total += attendance[i];
        }

        double average = total / 5.0;

        System.out.println("\n========== ATTENDANCE REPORT ==========");

        for (int i = 0; i < attendance.length; i++) {
            System.out.println("Student " + (i + 1) + " : " + attendance[i] + "%");
        }

        System.out.printf("Average Attendance : %.2f%%\n", average);

        sc.close();
    }
}