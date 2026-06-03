package kean.edu.calorietrackerapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class WeightActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private LineChart lineChart;
    private EditText edtNewWeight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weight);

        dbHelper = new DatabaseHelper(this);

        edtNewWeight = findViewById(R.id.edtNewWeight);
        Button btnSaveWeight = findViewById(R.id.btnSaveWeight);
        lineChart = findViewById(R.id.lineChart);

        loadGraph();

        btnSaveWeight.setOnClickListener(v -> saveWeight());
    }

    private void saveWeight() {
        String weightStr = edtNewWeight.getText().toString().trim();

        if (weightStr.isEmpty()) {
            Toast.makeText(this, "Enter a weight first", Toast.LENGTH_SHORT).show();
            return;
        }

        int weight = Integer.parseInt(weightStr);
        String today = getTodayDate();

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(
                "INSERT INTO weights(weight, date) VALUES(?, ?)",
                new Object[]{weight, today}
        );

        updateCalorieTarget(weight);

        edtNewWeight.setText("");
        Toast.makeText(this, "Weight saved!", Toast.LENGTH_SHORT).show();

        loadGraph();
    }

    private void updateCalorieTarget(int newWeight) {
        UserPreferences prefs = new UserPreferences(this);

        int age = prefs.getAge();
        int height = prefs.getHeight();
        String gender = prefs.getGender();
        String goal = prefs.getGoal();

        int bmi = (int) (newWeight / Math.pow(height / 100.0, 2));
        int newDailyTarget = CalorieCalculator.getDailyTarget(age, height, newWeight, gender, goal);

        prefs.saveUser(
                age,
                height,
                newWeight,
                gender,
                goal,
                bmi,
                newDailyTarget
        );
    }

    private void loadGraph() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT weight, date FROM weights ORDER BY date ASC",
                null
        );

        ArrayList<Entry> entries = new ArrayList<>();
        int index = 0;

        while (cursor.moveToNext()) {
            int weight = cursor.getInt(0);
            entries.add(new Entry(index, weight));
            index++;
        }

        cursor.close();

        if (entries.isEmpty()) {
            lineChart.clear();
            return;
        }

        LineDataSet set = new LineDataSet(entries, "Weight");
        set.setLineWidth(2f);
        set.setCircleRadius(4f);
        set.setDrawValues(false);

        lineChart.setData(new LineData(set));

        XAxis xAxis = lineChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);

        YAxis left = lineChart.getAxisLeft();
        left.setDrawGridLines(true);

        lineChart.getAxisRight().setEnabled(false);
        lineChart.getDescription().setEnabled(false);

        lineChart.invalidate();
    }

    private String getTodayDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());
    }
}
