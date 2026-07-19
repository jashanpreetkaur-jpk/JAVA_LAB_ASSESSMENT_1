package DAY_3;

import java.util.Scanner;

public class CollegeAdmissionProfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== COLLEGE ADMISSION PROFILE ==========");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Father's Name: ");
        String father = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();

        System.out.println("\n========== ADMISSION DETAILS ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Father Name  : " + father);
        System.out.println("Course       : " + course);
        System.out.println("Branch       : " + branch);
        System.out.println("Mobile No.   : " + mobile);

        sc.close();
    }
}