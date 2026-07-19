package DAY_7;

import java.util.Scanner;

public class WeeklyAttendanceRecorder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        char[] attendance = new char[5];

        System.out.println("========== WEEKLY ATTENDANCE RECORDER ==========");

        for (int i = 0; i < days.length; i++) {
            System.out.print("Enter Attendance for " + days[i] + " (P/A): ");
            attendance[i] = sc.next().charAt(0);
        }

        System.out.println("\n========== ATTENDANCE REPORT ==========");

        int present = 0;

        for (int i = 0; i < days.length; i++) {
            System.out.println(days[i] + " : " + attendance[i]);

            if (attendance[i] == 'P' || attendance[i] == 'p') {
                present++;
            }
        }

        System.out.println("Total Present Days : " + present);
        System.out.println("Total Absent Days  : " + (5 - present));

        sc.close();
    }
}