package kean.edu.calorietrackerapp;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressCalories;
    private TextView txtDailyTitle, txtDailyCalories, txtWeeklyCalories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressCalories = findViewById(R.id.progressCalories);
        txtDailyTitle = findViewById(R.id.txtDailyTitle);
        txtDailyCalories = findViewById(R.id.txtDailyCalories);
        txtWeeklyCalories = findViewById(R.id.txtWeeklyCalories);

        setupButtons();
        refreshUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshUI();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {
            refreshUI();
        }
    }

    private void setupButtons() {
        findViewById(R.id.btnAddMeal).setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddMealActivity.class);
            startActivityForResult(i, 1);
        });

        findViewById(R.id.btnWater).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, WaterActivity.class)));

        findViewById(R.id.btnCalendar).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CalendarActivity.class)));

        findViewById(R.id.btnWeight).setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, WeightActivity.class)));
    }

    private void refreshUI() {
        UserPreferences userPrefs = new UserPreferences(this);

        int dailyTarget = userPrefs.getDailyTarget();
        int todaysCalories = getTodaysCalories();
        int weeklyTotal = getWeeklyCalories();

        txtDailyCalories.setText("Daily Goal: " + dailyTarget + " kcal");
        txtDailyTitle.setText("Today's Calories: " + todaysCalories + " kcal");
        txtWeeklyCalories.setText("This Week: " + weeklyTotal + " kcal");

        progressCalories.setMax(dailyTarget);
        progressCalories.setProgress(todaysCalories);
    }

    private int getTodaysCalories() {
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        SQLiteDatabase db = new DatabaseHelper(this).getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(calories) FROM meals WHERE date = ?",
                new String[]{today}
        );

        int total = cursor.moveToFirst() ? cursor.getInt(0) : 0;
        cursor.close();
        return total;
    }

    private int getWeeklyCalories() {
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

        SQLiteDatabase db = new DatabaseHelper(this).getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(calories) FROM meals WHERE date >= date(?, '-6 days') AND date <= ?",
                new String[]{today, today}
        );

        int total = cursor.moveToFirst() ? cursor.getInt(0) : 0;
        cursor.close();
        return total;
    }
}
