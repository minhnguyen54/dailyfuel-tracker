package kean.edu.calorietrackerapp;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CalorieCalculatorTest {

    @Test
    public void getDailyTarget_returnsMaintenanceCaloriesForMaleProfile() {
        int target = CalorieCalculator.getDailyTarget(30, 180, 80, "Male", "Maintain Weight");

        assertEquals(2136, target);
    }

    @Test
    public void getDailyTarget_adjustsCaloriesForGoalDirection() {
        int maintain = CalorieCalculator.getDailyTarget(30, 165, 65, "Female", "Maintain Weight");
        int lose = CalorieCalculator.getDailyTarget(30, 165, 65, "Female", "Lose Weight");
        int gain = CalorieCalculator.getDailyTarget(30, 165, 65, "Female", "Gain Weight");

        assertTrue(lose < maintain);
        assertTrue(gain > maintain);
    }
}
