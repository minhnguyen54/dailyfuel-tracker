package kean.edu.calorietrackerapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WaterActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private TextView txtWaterTotal, txtWaterGoal;
    private ProgressBar progressWater;

    private static final int DAILY_GOAL_OZ = 64;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_water);

        dbHelper = new DatabaseHelper(this);

        txtWaterTotal = findViewById(R.id.txtWaterTotal);
        txtWaterGoal = findViewById(R.id.txtWaterGoal);
        progressWater = findViewById(R.id.progressWater);

        progressWater.setMax(DAILY_GOAL_OZ);
        txtWaterGoal.setText("Daily Goal: " + DAILY_GOAL_OZ + " oz");

        Button btnWater4 = findViewById(R.id.btnWater4);
        Button btnWater8 = findViewById(R.id.btnWater8);
        Button btnWater12 = findViewById(R.id.btnWater12);
        Button btnWater16 = findViewById(R.id.btnWater16);

        btnWater4.setOnClickListener(v -> addWater(4));
        btnWater8.setOnClickListener(v -> addWater(8));
        btnWater12.setOnClickListener(v -> addWater(12));
        btnWater16.setOnClickListener(v -> addWater(16));

        updateWaterDisplay();
    }

    private void addWater(int amount) {
        String todayDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());

        SQLiteDatabase writable = dbHelper.getWritableDatabase();

        writable.execSQL("INSERT INTO water(amount, date) VALUES(?, ?)",
                new Object[]{amount, todayDate});

        Toast.makeText(this, "Added " + amount + " oz!", Toast.LENGTH_SHORT).show();

        updateWaterDisplay();
    }

    private void updateWaterDisplay() {

        String todayDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT SUM(amount) FROM water WHERE date = ?",
                new String[]{todayDate});

        int total = 0;

        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();

        txtWaterTotal.setText("Water Today: " + total + " oz");
        progressWater.setProgress(total);
    }
}
