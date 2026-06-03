package kean.edu.calorietrackerapp;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import android.database.sqlite.SQLiteDatabase;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class AddMealActivity extends AppCompatActivity {

    private EditText edtFoodName, edtCalories;
    private DatabaseHelper dbHelper;
    private ArrayList<String> mealList;
    private ArrayList<MealEntry> pendingMeals;
    private ArrayAdapter<String> adapter;
    private ListView listMealItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_meal);

        dbHelper = new DatabaseHelper(this);

        edtFoodName = findViewById(R.id.edtFoodName);
        edtCalories = findViewById(R.id.edtCalories);
        Button btnSaveMeal = findViewById(R.id.btnSaveMeal);
        Button btnAddToMeal = findViewById(R.id.btnAddToMeal);
        Button btnQuick100 = findViewById(R.id.btnQuick100);
        Button btnQuick250 = findViewById(R.id.btnQuick250);
        Button btnQuick500 = findViewById(R.id.btnQuick500);
        listMealItems = findViewById(R.id.listMealItems);

        mealList = new ArrayList<>();
        pendingMeals = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, mealList);
        listMealItems.setAdapter(adapter);

        btnQuick100.setOnClickListener(v -> setCalories(100));
        btnQuick250.setOnClickListener(v -> setCalories(250));
        btnQuick500.setOnClickListener(v -> setCalories(500));

        btnAddToMeal.setOnClickListener(v -> addToMeal());

        btnSaveMeal.setOnClickListener(v -> saveAllMeals());
    }

    private void setCalories(int value) {
        String current = edtCalories.getText().toString().trim();
        int cal = current.isEmpty() ? 0 : parseCalories(current);
        if (cal < 0) {
            Toast.makeText(this, "Enter a valid calorie amount", Toast.LENGTH_SHORT).show();
            return;
        }
        cal += value;
        edtCalories.setText(String.valueOf(cal));
    }

    private void addToMeal() {
        String name = edtFoodName.getText().toString().trim();
        String calStr = edtCalories.getText().toString().trim();

        if (name.isEmpty() || calStr.isEmpty()) {
            Toast.makeText(this, "Enter name and calories", Toast.LENGTH_SHORT).show();
            return;
        }

        int calories = parseCalories(calStr);
        if (calories <= 0) {
            Toast.makeText(this, "Enter a valid calorie amount", Toast.LENGTH_SHORT).show();
            return;
        }

        pendingMeals.add(new MealEntry(name, calories));
        mealList.add(name + " (" + calories + " cal)");
        adapter.notifyDataSetChanged();

        edtFoodName.setText("");
        edtCalories.setText("");
    }

    private void saveAllMeals() {
        if (pendingMeals.isEmpty()) {
            Toast.makeText(this, "No items to save", Toast.LENGTH_SHORT).show();
            return;
        }

        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        for (MealEntry meal : pendingMeals) {
            db.execSQL(
                    "INSERT INTO meals(name, calories, date) VALUES(?, ?, ?)",
                    new Object[]{meal.name, meal.calories, today}
            );
        }

        Toast.makeText(this, "Meal saved!", Toast.LENGTH_SHORT).show();

        setResult(RESULT_OK);
        finish();
    }

    private int parseCalories(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static class MealEntry {
        private final String name;
        private final int calories;

        private MealEntry(String name, int calories) {
            this.name = name;
            this.calories = calories;
        }
    }
}
