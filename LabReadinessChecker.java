package DAY_1;

import java.util.Scanner;

public class LabReadinessChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== JAVA LAB READINESS CHECK ==========");

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Laboratory Name: ");
        String laboratoryName = sc.nextLine();

        System.out.println("\n----- LAB STATUS -----");
        System.out.println("Student Name : " + studentName);
        System.out.println("Laboratory   : " + laboratoryName);
        System.out.println("Status       : Java Environment is Ready");
        System.out.println("Compilation  : Successful");
        System.out.println("Execution    : Successful");

        sc.close();
    }
}