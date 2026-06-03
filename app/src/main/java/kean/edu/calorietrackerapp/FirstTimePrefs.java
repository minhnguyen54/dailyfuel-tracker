package kean.edu.calorietrackerapp;

import android.content.Context;
import android.content.SharedPreferences;

public class FirstTimePrefs {

    private static final String PREF_NAME = "APP_PREFS";
    private static final String KEY_FIRST_TIME = "first_time";

    private final SharedPreferences prefs;

    public FirstTimePrefs(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isFirstTime() {
        return prefs.getBoolean(KEY_FIRST_TIME, true);
    }

    public void setNotFirstTime() {
        prefs.edit().putBoolean(KEY_FIRST_TIME, false).apply();
    }
}
