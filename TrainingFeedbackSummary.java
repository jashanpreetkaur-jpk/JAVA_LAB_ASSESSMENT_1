package DAY_3;

import java.util.Scanner;

public class TrainingFeedbackSummary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== TRAINING FEEDBACK ==========");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Training Topic: ");
        String topic = sc.nextLine();

        System.out.print("Enter Rating (1-5): ");
        int rating = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Feedback: ");
        String feedback = sc.nextLine();

        System.out.println("\n========== FEEDBACK SUMMARY ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Topic        : " + topic);
        System.out.println("Rating       : " + rating + "/5");
        System.out.println("Feedback     : " + feedback);

        sc.close();
    }
}