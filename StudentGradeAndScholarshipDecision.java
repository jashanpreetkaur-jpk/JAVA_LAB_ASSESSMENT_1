package DAY_4;

import java.util.Scanner;

public class StudentGradeAndScholarshipDecision {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== STUDENT GRADE & SCHOLARSHIP ==========");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Percentage: ");
        double percentage = sc.nextDouble();

        char grade;
        String scholarship;

        if (percentage >= 90) {
            grade = 'A';
            scholarship = "Eligible";
        } else if (percentage >= 75) {
            grade = 'B';
            scholarship = "Eligible";
        } else if (percentage >= 60) {
            grade = 'C';
            scholarship = "Not Eligible";
        } else {
            grade = 'F';
            scholarship = "Not Eligible";
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("Grade        : " + grade);
        System.out.println("Scholarship  : " + scholarship);

        sc.close();
    }
}