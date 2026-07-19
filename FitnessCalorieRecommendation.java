package DAY_5;

import java.util.Scanner;

public class FitnessCalorieRecommendation {

    static double calculateCalories(double weight) {
        return weight * 30;
    }

    static void displayRecommendation(double calories) {

        System.out.println("\n========== DAILY CALORIE RECOMMENDATION ==========");
        System.out.printf("Recommended Calories : %.2f kcal\n", calories);

        if (calories < 1800) {
            System.out.println("Recommendation : Light Diet");
        } else if (calories <= 2500) {
            System.out.println("Recommendation : Balanced Diet");
        } else {
            System.out.println("Recommendation : High Energy Diet");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========== FITNESS CALORIE RECOMMENDATION ==========");

        System.out.print("Enter Your Weight (kg): ");
        double weight = sc.nextDouble();

        double calories = calculateCalories(weight);

        displayRecommendation(calories);

        sc.close();
    }
}