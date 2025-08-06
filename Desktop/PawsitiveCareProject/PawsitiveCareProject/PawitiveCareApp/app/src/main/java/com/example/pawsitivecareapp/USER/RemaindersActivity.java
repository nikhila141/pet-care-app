package com.example.pawsitivecareapp.USER;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.AdminViewDietPlansAdap;
import com.example.pawsitivecareapp.ADAPTER.AdminViewUserAdap;
import com.example.pawsitivecareapp.ADAPTER.UserViewRemainderAdap;
import com.example.pawsitivecareapp.ADMIN.ViewDietPlans;
import com.example.pawsitivecareapp.Common.Base64;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RemaindersActivity extends AppCompatActivity {

    EditText remtype,remdate,remtime,remnotes;
    Spinner petname;
    Button rembtn;
    String ty,da,ti,no,na,pid,uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remainders);

        remtype = findViewById(R.id.reminder_type);
        petname = findViewById(R.id.pet_name);
        remdate = findViewById(R.id.reminder_date);
        remtime = findViewById(R.id.reminder_time);
        remnotes = findViewById(R.id.additional_notes);
        rembtn=findViewById(R.id.remai);

        // Retrieve `uid` from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
        uid = sharedPreferences.getString("UID", ""); // Fetch UID from stored preferences

        // Ensure `uid` is retrieved successfully before calling `getPetname(uid)`
        if (uid != null && !uid.isEmpty()) {
            getPetname(uid);
        } else {
            Toast.makeText(this, "User ID not found", Toast.LENGTH_SHORT).show();
        }


        remdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar mcurrentDate = Calendar.getInstance();
                int year = mcurrentDate.get(Calendar.YEAR);
                int month = mcurrentDate.get(Calendar.MONTH);
                int day = mcurrentDate.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog mDatePicker = new DatePickerDialog(
                        v.getContext(),
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datepicker, int selectedYear, int selectedMonth, int selectedDay) {

                                selectedMonth += 1;

                                da = selectedMonth + "/" + selectedDay + "/" + selectedYear;
                                remdate.setText(da);
                            }
                        },
                        year, month, day
                );

                mDatePicker.setTitle("Select Date");

                // Show the date picker dialog
                mDatePicker.show();
            }
        });

        remtime.setOnClickListener(new View.OnClickListener() {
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

                                remtime.setText(ti);
                            }
                        },
                        hour, minute, false // 24-hour format
                );

                mTimePicker.setTitle("Select Time");
                mTimePicker.show();
            }
        });


        rembtn.setOnClickListener(v -> {
            ty = remtype.getText().toString();
            da = remdate.getText().toString();
            ti = remtime.getText().toString();
            no = remnotes.getText().toString();
            na = petname.getSelectedItem().toString();
            if (na.isEmpty()) {
                Snackbar.make(petname, "Please Enter Pet Name", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (ty.isEmpty()) {
                Snackbar.make(remtype, "Please Enter Remindertype", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (da.isEmpty()) {
                Snackbar.make(remdate, "Please Enter date", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (ti.isEmpty()) {
                Snackbar.make(remtime, "Please Enter time", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else if (no.isEmpty()) {
                Snackbar.make(remnotes, "Please Enter Special notes", Snackbar.LENGTH_LONG)
                        .setAction("dismiss", new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {

                            }
                        })
                        .setActionTextColor(getResources().getColor(android.R.color.holo_red_light)).show();
            } else {
                addRemainder();
            }
        });
    }

    private void getPetname(String uid) {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONArray jsonArray = new JSONArray(response);

                    // Create a map to store u_id and name
                    Map<String, String> nameIdMap = new HashMap<>();

                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String pid = jsonObject.getString("pid");
                        String pname = jsonObject.getString("pname");

                        // Add the u_id and name to the map
                        nameIdMap.put(pname, pid);

                        // Debugging: Print p_id and name
                        System.out.println("pid: " + pid + ", pname: " + pname);
                    }

                    // Debugging: Print the map
                    System.out.println("NameIdMap: " + nameIdMap);

                    // Set up adapter for 'conduct' spinner with fetched names and a heading
                    String[] adapterData = new String[nameIdMap.size() + 1];
                    adapterData[0] = "Select My Pet";
                    int index = 1;
                    for (String pname : nameIdMap.keySet()) {
                        adapterData[index++] = pname;
                    }

                    ArrayAdapter<String> petAdapter = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, adapterData) {
                        @Override
                        public boolean isEnabled(int position) {
                            return position != 0;
                        }

                        @RequiresApi(api = Build.VERSION_CODES.O)
                        @Override
                        public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                            View view = super.getDropDownView(position, convertView, parent);
                            TextView textView = (TextView) view;
                            if (position == 0) {
                                Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
                                textView.setTypeface(typeface);
                                textView.setTextColor(Color.GRAY);
                                textView.setBackgroundColor(Color.LTGRAY);
                            } else {
                                textView.setTextColor(Color.RED);
                                Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
                                textView.setTypeface(typeface);
                            }
                            return view;
                        }

                        @Override
                        public View getView(int position, View convertView, ViewGroup parent) {
                            View view = super.getView(position, convertView, parent);
                            TextView textView = (TextView) view;
                            Typeface typeface = ResourcesCompat.getFont(getApplicationContext(), R.font.luxurious_roman);
                            textView.setTypeface(typeface);
                            return view;
                        }
                    };

                    petAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    petname.setAdapter(petAdapter);

                    // Set listener for spinner item selection
                    petname.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            // Assuming you have a variable to store the selected priest's name
                            String selectedPetName = petname.getSelectedItem().toString();

                            // Set p_id based on the selected pet's name
                            pid = nameIdMap.get(selectedPetName);
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parentView) {
                            // Handle the case where no pet is selected
                            pid = null;
                        }
                    });

                } catch (JSONException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(), "Error parsing JSON", Toast.LENGTH_SHORT).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "My Error :" + error, Toast.LENGTH_SHORT).show();
                Log.i("My Error", "" + error);
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> map = new HashMap<>();
                map.put("requestType", "getPetName");
                map.put("uid", uid);  // Now passing `uid` properly
                return map;
            }
        };
        queue.add(request);
    }

    void addRemainder() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override

            public void onResponse(String response) {

                if (!response.trim().equals("failed")) {
                    Toast.makeText(RemaindersActivity.this, "Remainder Added Successfull", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), UserViewRemainderAdap.class));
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
                String uid;
                SharedPreferences sh = getApplicationContext().getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                uid = sh.getString("UID", "not_data");
                Map<String, String> map = new HashMap<String, String>();
                map.put("requestType", "Add_reminders");
                map.put("uid", uid);
                map.put("petid", pid);
                map.put("remtype", ty);
                map.put("remdate", da);
                map.put("remtime", ti);
                map.put("remnotes", no);
                return map;
            }
        };
        queue.add(request);
    }
}