package DAY_9;

import java.util.Scanner;

public class HostelElectricityMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] units = new int[3][4];

        System.out.println("========== HOSTEL ELECTRICITY MATRIX ==========");

        for (int i = 0; i < 3; i++) {

            System.out.println("\nEnter Electricity Units for Room " + (i + 1));

            for (int j = 0; j < 4; j++) {

                System.out.print("Week " + (j + 1) + ": ");
                units[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n========== MONTHLY REPORT ==========");

        for (int i = 0; i < 3; i++) {

            int total = 0;

            for (int j = 0; j < 4; j++) {
                total += units[i][j];
            }

            System.out.println("Room " + (i + 1) + " Total Units = " + total);
        }

        sc.close();
    }
}