package edu.numadsp26_ananyasimha.minischeduler;


import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LifecycleDemoActivity extends AppCompatActivity {

    private static final String TAG = "LifecycleDemo";
    private TextView logText;
    private final StringBuilder logBuilder = new StringBuilder();

    private void log(String msg) {
        logBuilder.append(msg).append("\n");
        logText.setText(logBuilder.toString());
        Log.d(TAG, msg);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lifecycle_demo);
        logText = findViewById(R.id.lifecycleLog);
        log("onCreate\n");
    }

    @Override protected void onStart() { super.onStart(); log("onStart\n"); }
    @Override protected void onResume() { super.onResume(); log("onResume\n"); }
    @Override protected void onPause() { log("onPause\n"); super.onPause(); }
    @Override protected void onStop() { log("onStop\n"); super.onStop(); }
    @Override protected void onRestart() { super.onRestart(); log("onRestart\n"); }
    @Override protected void onDestroy() { log("onDestroy\n"); super.onDestroy(); }
}

