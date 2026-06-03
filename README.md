# DailyFuel Tracker

Android app for tracking daily calories, water intake, weight trends, and personalized nutrition goals with local SQLite storage.

## Overview

DailyFuel Tracker is a native Android application that helps users monitor essential nutrition and wellness metrics in one lightweight local app. Users complete a first-run profile setup, receive an estimated daily calorie target, log meals and water intake, review daily summaries by calendar date, and track weight changes over time.

The project is built with Java, Android XML layouts, Gradle, SQLite, SharedPreferences, and MPAndroidChart. It is intentionally offline-first: user data is stored on the device and no backend service is required.

## Key Features

- First-run profile setup for age, height, weight, gender, and fitness goal
- Estimated daily calorie target based on BMR and goal direction
- Meal logging with calorie totals for the current day and rolling week
- Water intake tracking with preset ounce increments and daily progress
- Calendar-based daily summaries for meals, calories, and water
- Weight logging with a line chart for trend visualization
- Local persistence using SQLite and SharedPreferences

## Tech Stack

- Language: Java
- Platform: Android
- UI: Android XML layouts with AppCompat
- Persistence: SQLite and SharedPreferences
- Charts: MPAndroidChart
- Build system: Gradle with Android Gradle Plugin
- Tests: JUnit and Android instrumentation tests

## Requirements

- Android Studio
- Android SDK installed locally
- JDK compatible with the Android Gradle Plugin used by the project
- Gradle wrapper included in the repository

The project currently targets:

- `compileSdk 32`
- `targetSdk 32`
- `minSdk 16`
- Android Gradle Plugin `7.3.0`

## Setup and Run

1. Clone the repository.

   ```bash
   git clone <repository-url>
   cd <repository-folder>
   ```

2. Open the project in Android Studio.

3. Let Android Studio sync Gradle dependencies.

4. Confirm that `local.properties` exists locally and points to your Android SDK. Android Studio usually creates this file automatically.

5. Run the app on an emulator or Android device.

Command-line options:

```bash
./gradlew test
./gradlew assembleDebug
```

## Dependencies

Primary dependencies are declared in [`app/build.gradle`](app/build.gradle):

- `com.android.support:appcompat-v7:28.0.0`
- `com.android.support.constraint:constraint-layout:2.0.4`
- `com.github.PhilJay:MPAndroidChart:v3.0.3`
- `junit:junit:4.13.2`
- Android support test runner and Espresso

No `requirements.txt`, `package.json`, `Pipfile`, or `pyproject.toml` is needed because this is a Gradle-based Android project.

## Environment Variables

No environment variables are required for normal development.

Use `.env.example` as the template if future features require secrets or API keys. Do not commit real `.env` files, signing keys, `local.properties`, APKs, local database exports, or build outputs.

## Project Structure

```text
.
├── app/
│   ├── build.gradle                 # Android app module configuration
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml  # App manifest and activity declarations
│       │   ├── java/                # Java activities and persistence helpers
│       │   └── res/                 # Layouts, drawables, themes, and strings
│       ├── test/                    # Local JVM unit tests
│       └── androidTest/             # Instrumented Android tests
├── gradle/wrapper/                  # Gradle wrapper files
├── build.gradle                     # Top-level Gradle plugin configuration
├── settings.gradle                  # Project/module settings
├── gradle.properties                # Gradle build settings
├── .env.example                     # Environment variable documentation
└── .gitignore                       # Release-focused ignore rules
```

## Future Improvements

- Migrate from Android Support libraries to AndroidX.
- Replace deprecated `startActivityForResult` usage with the Activity Result API.
- Add editable and deletable entries for meals, water, and weight logs.
- Add input validation for realistic profile, meal, water, and weight ranges.
- Add Room persistence and repository classes for more maintainable database access.
- Add more focused unit and instrumentation coverage for persistence and user flows.
- Add export/import functionality for user health logs.
- Modernize the visual design and add adaptive layouts for more screen sizes.

## Author

Created by Minh.

This project is suitable for portfolio review as a native Android application demonstrating local persistence, multi-screen navigation, user preference storage, and data visualization.
