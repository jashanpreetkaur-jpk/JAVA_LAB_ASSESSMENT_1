package DAY_6;

import java.util.Scanner;

public class CampusAreaUtility {

    static double calculateArea(double length, double width) {
        return length * width;
    }

    static double calculatePerimeter(double length, double width) {
        return 2 * (length + width);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== CAMPUS AREA UTILITY ==========");

        System.out.print("Enter Length (m): ");
        double length = sc.nextDouble();

        System.out.print("Enter Width (m): ");
        double width = sc.nextDouble();

        System.out.println("\nArea       : " + calculateArea(length, width) + " sq.m");
        System.out.println("Perimeter  : " + calculatePerimeter(length, width) + " m");

        sc.close();
    }
}