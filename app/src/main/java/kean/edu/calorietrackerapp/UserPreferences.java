package kean.edu.calorietrackerapp;

import android.content.Context;
import android.content.SharedPreferences;

public class UserPreferences {

    private static final String PREF_NAME = "USER_PROFILE";

    private static final String KEY_AGE = "age";
    private static final String KEY_HEIGHT = "height";
    private static final String KEY_WEIGHT = "weight";
    private static final String KEY_GENDER = "gender";
    private static final String KEY_GOAL = "goal";
    private static final String KEY_BMI = "bmi";
    private static final String KEY_DAILY_TARGET = "dailyTarget";

    private final SharedPreferences prefs;

    public UserPreferences(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveUser(int age,
                         int height,
                         int weight,
                         String gender,
                         String goal,
                         int bmi,
                         int dailyTarget) {

        prefs.edit()
                .putInt(KEY_AGE, age)
                .putInt(KEY_HEIGHT, height)
                .putInt(KEY_WEIGHT, weight)
                .putString(KEY_GENDER, gender)
                .putString(KEY_GOAL, goal)
                .putInt(KEY_BMI, bmi)
                .putInt(KEY_DAILY_TARGET, dailyTarget)
                .apply();
    }

    public int getAge() {
        return prefs.getInt(KEY_AGE, 0);
    }

    public int getHeight() {
        return prefs.getInt(KEY_HEIGHT, 0);
    }

    public int getWeight() {
        return prefs.getInt(KEY_WEIGHT, 0);
    }

    public String getGender() {
        return prefs.getString(KEY_GENDER, "Male");
    }

    public String getGoal() {
        return prefs.getString(KEY_GOAL, "Maintain Weight");
    }

    public int getBMI() {
        return prefs.getInt(KEY_BMI, 0);
    }

    public int getDailyTarget() {
        return prefs.getInt(KEY_DAILY_TARGET, 0);
    }
}
