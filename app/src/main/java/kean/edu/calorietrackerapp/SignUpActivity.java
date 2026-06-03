package kean.edu.calorietrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

public class SignUpActivity extends AppCompatActivity {

    private FirstTimePrefs firstTimePrefs;
    private UserPreferences userPrefs;

    private EditText edtAge, edtHeight, edtWeight;
    private Spinner spinnerGoal;
    private RadioGroup genderGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        firstTimePrefs = new FirstTimePrefs(this);
        userPrefs = new UserPreferences(this);

        if (!firstTimePrefs.isFirstTime()) {
            goToMain();
            return;
        }

        setContentView(R.layout.activity_sign_up);

        edtAge = findViewById(R.id.edtAge);
        edtHeight = findViewById(R.id.edtHeight);
        edtWeight = findViewById(R.id.edtWeight);
        spinnerGoal = findViewById(R.id.spinnerGoal);
        genderGroup = findViewById(R.id.genderGroup);
        Button btnContinue = findViewById(R.id.btnContinue);

        setupGoalSpinner();

        btnContinue.setOnClickListener(v -> handleSignUp());
    }

    private void setupGoalSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.goal_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGoal.setAdapter(adapter);
    }

    private void handleSignUp() {
        int age = parseInt(edtAge.getText().toString());
        int height = parseInt(edtHeight.getText().toString());
        int weight = parseInt(edtWeight.getText().toString());
        String goal = spinnerGoal.getSelectedItem().toString();
        String gender = getSelectedGender();

        if (age <= 0 || height <= 0 || weight <= 0 || gender == null) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int bmi = (int) (weight / Math.pow(height / 100.0, 2));
        int dailyTarget = CalorieCalculator.getDailyTarget(age, height, weight, gender, goal);

        userPrefs.saveUser(age, height, weight, gender, goal, bmi, dailyTarget);
        firstTimePrefs.setNotFirstTime();

        goToMain();
    }

    private String getSelectedGender() {
        int id = genderGroup.getCheckedRadioButtonId();
        if (id == R.id.radioMale) return "Male";
        if (id == R.id.radioFemale) return "Female";
        if (id == R.id.radioOther) return "Other";
        return null;
    }

    private int parseInt(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (Exception e) {
            return -1;
        }
    }

    private void goToMain() {
        startActivity(new Intent(SignUpActivity.this, MainActivity.class));
        finish();
    }
}
