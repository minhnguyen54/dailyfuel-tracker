package kean.edu.calorietrackerapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;

public class DailySummaryActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private TextView txtSelectedDate, txtDayCalories, txtDayWater;
    private ListView listMeals;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_summary);

        dbHelper = new DatabaseHelper(this);

        txtSelectedDate = findViewById(R.id.txtSelectedDate);
        txtDayCalories = findViewById(R.id.txtDayCalories);
        txtDayWater = findViewById(R.id.txtDayWater);
        listMeals = findViewById(R.id.listMeals);

        String date = getIntent().getStringExtra("date");
        txtSelectedDate.setText(date);

        loadSummary(date);
    }

    private void loadSummary(String date) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        int calories = getTotal(db,
                "SELECT SUM(calories) FROM meals WHERE date = ?",
                new String[]{date});

        int water = getTotal(db,
                "SELECT SUM(amount) FROM water WHERE date = ?",
                new String[]{date});

        txtDayCalories.setText("Calories: " + calories);
        txtDayWater.setText("Water: " + water + " oz");

        loadMeals(db, date);
    }

    private void loadMeals(SQLiteDatabase db, String date) {

        Cursor cursor = db.rawQuery(
                "SELECT name, calories FROM meals WHERE date = ?",
                new String[]{date}
        );

        ArrayList<HashMap<String, String>> mealList = new ArrayList<>();

        while (cursor.moveToNext()) {
            HashMap<String, String> map = new HashMap<>();
            map.put("name", cursor.getString(0));
            map.put("cal", cursor.getString(1) + " kcal");
            mealList.add(map);
        }
        cursor.close();

        SimpleAdapter adapter = new SimpleAdapter(
                this,
                mealList,
                android.R.layout.simple_list_item_2,
                new String[]{"name", "cal"},
                new int[]{android.R.id.text1, android.R.id.text2}
        );

        listMeals.setAdapter(adapter);
    }

    private int getTotal(SQLiteDatabase db, String query, String[] args) {
        Cursor cursor = db.rawQuery(query, args);

        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();

        return total;
    }
}
