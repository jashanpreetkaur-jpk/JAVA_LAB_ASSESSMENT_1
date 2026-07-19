package DAY_5;

import java.util.Scanner;

public class ModularStudentResultService {

    static int calculateTotal(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    static double calculatePercentage(int total) {
        return total / 3.0;
    }

    static void displayResult(String name, int total, double percentage) {
        System.out.println("\n========== RESULT ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total);
        System.out.printf("Percentage   : %.2f%%\n", percentage);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== MODULAR STUDENT RESULT SERVICE ==========");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks of Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Marks of Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Marks of Subject 3: ");
        int m3 = sc.nextInt();

        int total = calculateTotal(m1, m2, m3);
        double percentage = calculatePercentage(total);

        displayResult(name, total, percentage);

        sc.close();
    }
}