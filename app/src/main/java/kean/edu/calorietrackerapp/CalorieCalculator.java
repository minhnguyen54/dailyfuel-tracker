package kean.edu.calorietrackerapp;

public class CalorieCalculator {

    public static int getDailyTarget(int age, int height, int weight, String gender, String goal) {
        double bmr;

        if (gender != null && gender.equalsIgnoreCase("female")) {
            bmr = 10 * weight + 6.25 * height - 5 * age - 161;
        } else {
            bmr = 10 * weight + 6.25 * height - 5 * age + 5;
        }

        double maintenance = bmr * 1.2;
        String g = goal == null ? "" : goal.toLowerCase();

        if (g.contains("lose")) {
            return (int) (maintenance - 400);
        } else if (g.contains("gain")) {
            return (int) (maintenance + 300);
        } else {
            return (int) maintenance;
        }
    }
}
