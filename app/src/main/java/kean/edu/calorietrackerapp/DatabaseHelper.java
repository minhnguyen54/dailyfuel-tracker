package kean.edu.calorietrackerapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "calorie_tracker.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        createMealsTable(db);
        createWaterTable(db);
        createWeightsTable(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS meals");
        db.execSQL("DROP TABLE IF EXISTS water");
        db.execSQL("DROP TABLE IF EXISTS weights");
        onCreate(db);
    }

    // TABLE CREATION

    private void createMealsTable(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE meals (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "name TEXT NOT NULL, " +
                        "calories INTEGER NOT NULL, " +
                        "date TEXT NOT NULL" +
                        ")"
        );
    }

    private void createWaterTable(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE water (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "amount INTEGER NOT NULL, " +
                        "date TEXT NOT NULL" +
                        ")"
        );
    }

    private void createWeightsTable(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE weights (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "weight INTEGER NOT NULL, " +
                        "date TEXT NOT NULL" +
                        ")"
        );
    }
}
