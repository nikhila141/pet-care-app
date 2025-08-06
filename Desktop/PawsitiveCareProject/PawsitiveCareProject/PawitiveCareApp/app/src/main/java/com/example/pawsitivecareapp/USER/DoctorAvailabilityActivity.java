package com.example.pawsitivecareapp.USER;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.Toast;

import com.example.pawsitivecareapp.R;

public class DoctorAvailabilityActivity extends AppCompatActivity {
    CalendarView calendarView;
    String doctorId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_availability);

        calendarView = findViewById(R.id.calendarView);
        doctorId = getIntent().getStringExtra("did"); // Get doctor ID

        // Sample: Show a message when a date is selected
        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            String selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
            Toast.makeText(getApplicationContext(), "Selected: " + selectedDate, Toast.LENGTH_SHORT).show();
        });


    }
}