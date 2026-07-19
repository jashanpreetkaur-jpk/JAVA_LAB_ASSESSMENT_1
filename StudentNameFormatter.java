package DAY_10;

import java.util.Scanner;

public class StudentNameFormatter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== STUDENT NAME FORMATTER ==========");

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.println("\n========== FORMATTED OUTPUT ==========");
        System.out.println("Original Name     : " + name);
        System.out.println("Uppercase         : " + name.toUpperCase());
        System.out.println("Lowercase         : " + name.toLowerCase());
        System.out.println("Trimmed Name      : " + name.trim());
        System.out.println("Name Length       : " + name.trim().length());

        sc.close();
    }
}