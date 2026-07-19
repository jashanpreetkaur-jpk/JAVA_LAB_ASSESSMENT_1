package DAY_9;

import java.util.Scanner;

public class QuizResponseEvaluation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[] answerKey = {'A', 'B', 'C', 'D', 'A'};
        char[] studentAnswer = new char[5];

        int score = 0;

        System.out.println("========== QUIZ RESPONSE EVALUATION ==========");

        for (int i = 0; i < answerKey.length; i++) {

            System.out.print("Answer for Question " + (i + 1) + ": ");
            studentAnswer[i] = Character.toUpperCase(sc.next().charAt(0));

            if (studentAnswer[i] == answerKey[i]) {
                score++;
            }
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (answerKey.length - score));
        System.out.println("Score           : " + score + "/" + answerKey.length);

        sc.close();
    }
}