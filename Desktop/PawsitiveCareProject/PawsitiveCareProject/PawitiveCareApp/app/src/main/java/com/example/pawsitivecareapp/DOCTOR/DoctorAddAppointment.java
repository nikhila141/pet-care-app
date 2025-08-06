package com.example.pawsitivecareapp.DOCTOR;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.android.material.snackbar.Snackbar;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class DoctorAddAppointment extends AppCompatActivity {

    EditText date,time,fee;
    Button savebtn;
    String na,pna,da,ti,fe,uid,di_id,petid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_add_appointment);

        TextView name=findViewById(R.id.na);
        TextView pname=findViewById(R.id.pna);
        date=findViewById(R.id.date);
        time=findViewById(R.id.time);
        fee=findViewById(R.id.fee);
        savebtn=findViewById(R.id.btn);

        Intent i = getIntent();
        uid = i.getExtras().getString("u_id");
        di_id = i.getExtras().getString("dis_id");
        petid = i.getExtras().getString("petid");
        na = i.getExtras().getString("name");
        pna = i.getExtras().getString("pname");

        name.setText(na);
        pname.setText(pna);

        date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar mcurrentDate = Calendar.getInstance();
                int year = mcurrentDate.get(Calendar.YEAR);
                int month = mcurrentDate.get(Calendar.MONTH);
                int day = mcurrentDate.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog mDatePicker = new DatePickerDialog(
                        v.getContext(), // Use the context of the clicked view
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datepicker, int selectedYear, int selectedMonth, int selectedDay) {
                                // Month is zero-based, so add 1 to the month value
                                selectedMonth += 1;

                                // Format the date in a user-friendly way
                                da = selectedMonth + "/" + selectedDay + "/" + selectedYear;
                                date.setText(da);
                            }
                        },
                        year, month, day
                );

                mDatePicker.setTitle("Select Date");

                // Show the date picker dialog
                mDatePicker.show();
            }
        });
        time.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar mCurrentTime = Calendar.getInstance();
                int hour = mCurrentTime.get(Calendar.HOUR_OF_DAY);
                int minute = mCurrentTime.get(Calendar.MINUTE);

                // TimePickerDialog for selecting time
                TimePickerDialog mTimePicker = new TimePickerDialog(
                        v.getContext(),
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePicker timePicker, int selectedHour, int selectedMinute) {
                                // Format the selected time
                                String amPm = (selectedHour < 12) ? "AM" : "PM";
                                selectedHour = (selectedHour > 12) ? selectedHour - 12 : selectedHour;
                                ti = String.format("%02d:%02d %s", selectedHour, selectedMinute, amPm);

                                time.setText(ti);
                            }
                        },
                        hour, minute, false // 24-hour format
                );

                mTimePicker.setTitle("Select Time");
                mTimePicker.show();
            }
        });

        savebtn.setOnClickListener(v -> {

            fe=fee.getText().toString();

            if(fe.isEmpty()){
                Snackbar.make(fee, "Please Enter Fee", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else{
                add_Appoint();
            }

        });
    }
    private void add_Appoint() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override

            public void onResponse(String response) {

                if (!response.trim().equals("failed")) {
                    Toast.makeText(DoctorAddAppointment.this, "Added successful ", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), DoctorHome.class));
                } else {
                    Toast.makeText(getApplicationContext(), "Failed" + response, Toast.LENGTH_SHORT).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

                Toast.makeText(getApplicationContext(), "my Error :" + error, Toast.LENGTH_SHORT).show();
                Log.i("My Error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                String did;
                SharedPreferences sh = getApplicationContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                did=sh.getString("UID","not_data");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "add_Appoint");
                map.put("did", did);
                map.put("u_id", uid);
                map.put("dis_id", di_id);
                map.put("petid", petid);
                map.put("fee", fe);
                map.put("date",da);
                map.put("time",ti);
                return map;
            }
        };
        queue.add(request);
    }
}