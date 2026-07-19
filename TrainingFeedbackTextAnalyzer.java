package DAY_10;

import java.util.Scanner;

public class TrainingFeedbackTextAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== TRAINING FEEDBACK ANALYZER ==========");

        System.out.print("Enter Feedback: ");
        String feedback = sc.nextLine();

        System.out.println("\n========== ANALYSIS ==========");
        System.out.println("Original Feedback : " + feedback);
        System.out.println("Total Characters  : " + feedback.length());
        System.out.println("Uppercase         : " + feedback.toUpperCase());
        System.out.println("Lowercase         : " + feedback.toLowerCase());

        sc.close();
    }
}