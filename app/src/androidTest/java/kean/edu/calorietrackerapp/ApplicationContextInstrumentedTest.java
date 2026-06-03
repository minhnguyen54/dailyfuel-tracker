package kean.edu.calorietrackerapp;

import android.content.Context;
import android.support.test.InstrumentationRegistry;
import android.support.test.runner.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;

@RunWith(AndroidJUnit4.class)
public class ApplicationContextInstrumentedTest {

    @Test
    public void appContext_usesExpectedPackageName() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();

        assertEquals("kean.edu.calorietrackerapp", appContext.getPackageName());
    }
}
