package DAY_10;

import java.util.Scanner;

public class CollegeEmailValidator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== COLLEGE EMAIL VALIDATOR ==========");

        System.out.print("Enter College Email: ");
        String email = sc.nextLine();

        if (email.endsWith("@chitkara.edu.in")) {
            System.out.println("Valid College Email.");
        } else {
            System.out.println("Invalid College Email.");
        }

        sc.close();
    }
}