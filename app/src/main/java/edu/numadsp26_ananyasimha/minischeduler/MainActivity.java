package edu.numadsp26_ananyasimha.minischeduler;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int REQ_LOCATION = 100;

    private TextView eventTitle;
    private TextView eventTime;
    private TextView eventLocation;
    private TextView debugContext;

    private EventItem[] events;
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        eventTitle = findViewById(R.id.eventTitle);
        eventTime = findViewById(R.id.eventTime);
        eventLocation = findViewById(R.id.eventLocation);
        debugContext = findViewById(R.id.debugContext);

        // Sample events
        events = new EventItem[] {
                new EventItem("CS5520 Lecture", "Fri 9:00 AM", "Room 916"),
                new EventItem("CS5520 Lab", "Wed 11:00 AM", "Lab 202"),
                new EventItem("Project Meeting", "Fri 4:30 PM", "Online")
        };

        updateEventCard();

        String appCtx = getApplicationContext().getPackageName();
        String activityCtx = this.getClass().getSimpleName();
        debugContext.setText(
                "App: " + appCtx + "\n" +
                        "Screen: " + activityCtx
        );
    }

    private void updateEventCard() {
        EventItem e = events[currentIndex];
        eventTitle.setText(e.title);
        eventTime.setText(e.time);
        eventLocation.setText(e.location);
    }

    public void nextEvent(View view) {
        currentIndex = (currentIndex + 1) % events.length;
        updateEventCard();
    }

    public void openLifecycleDemo(View view) {
        startActivity(new Intent(this, LifecycleDemoActivity.class));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_lifecycle_demo) {
            openLifecycleDemo(null);
            return true;
        } else if (id == R.id.menu_request_permission) {
            requestLocationPermission();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void requestLocationPermission() {
        String permission = Manifest.permission.ACCESS_FINE_LOCATION;

        if (ContextCompat.checkSelfPermission(this, permission)
                == PackageManager.PERMISSION_GRANTED) {
            eventLocation.setText("Location permission already granted.");
        } else {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{permission},
                    REQ_LOCATION
            );
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQ_LOCATION) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                eventLocation.setText("Location permission granted (could show room GPS later).");
            } else {
                eventLocation.setText("Location permission denied.");
            }
        }
    }

    // helper for widget to get the "current" event
    public EventItem getCurrentEvent() {
        return events[currentIndex];
    }
}
