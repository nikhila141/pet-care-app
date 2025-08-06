package com.example.pawsitivecareapp.USER;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.pawsitivecareapp.ADAPTER.UserViewRemainderAdap;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.Common.Utility;
import com.example.pawsitivecareapp.R;
import com.google.gson.Gson;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ViewPetRemainders extends AppCompatActivity {

    ListView remlist;
    ImageView add;
    List<PawCareModel> arrayList;
    public UserViewRemainderAdap adap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_pet_remainders);

        remlist = findViewById(R.id.remai);
        add = findViewById(R.id.addrem);
        arrayList = new ArrayList<>();

        // Request POST_NOTIFICATIONS permission for Android 13+
        if (Build.VERSION.SDK_INT >= 33) {  // Android 13+
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
        }

        viewRemainder();

        add.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), RemaindersActivity.class);
            startActivity(intent);
        });

        // 🔥 Set Click Listener for the list items
        remlist.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                PawCareModel selectedReminder = arrayList.get(position);
                sendLocalNotification(selectedReminder);
            }
        });
    }

    private void viewRemainder() {
        com.android.volley.RequestQueue queue = Volley.newRequestQueue(getApplicationContext());

        StringRequest request = new StringRequest(Request.Method.POST, Utility.url, new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                Log.d("******", response);
                if (!response.trim().equals("failed")) {
                    Gson gson = new Gson();
                    arrayList = Arrays.asList(gson.fromJson(response.trim(), PawCareModel[].class));
                    adap = new UserViewRemainderAdap(ViewPetRemainders.this, arrayList);
                    remlist.setAdapter(adap);
                } else {
                    Toast.makeText(getApplicationContext(), "No data found", Toast.LENGTH_LONG).show();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(getApplicationContext(), "Error: " + error, Toast.LENGTH_LONG).show();
            }
        }) {
            @Override
            protected Map<String, String> getParams() {
                SharedPreferences sharedPreferences = getSharedPreferences("profileprefer", Context.MODE_PRIVATE);
                String uid = sharedPreferences.getString("UID", "");
                Map<String, String> map = new HashMap<>();
                map.put("requestType", "UserViewRemainders");
                map.put("uid", uid);
                return map;
            }
        };
        queue.add(request);
    }

    // ✅ **Method to Send Local Notification on Click**
    private void sendLocalNotification(PawCareModel reminder) {
        String channelId = "PET_REMINDER_CHANNEL";

        // Format Date & Time Correctly
        String formattedDateTime = formatDateTime(reminder.getRemdate(), reminder.getRemtime());

        // Create Notification Channel (Android 8.0+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Pet Reminder Channel";
            String description = "Channel for Pet Reminders";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(channelId, name, importance);
            channel.setDescription(description);
            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }

        // Prepare Notification Content
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, channelId)
                .setSmallIcon(R.drawable.logopaw) // Ensure you have this icon in drawable
                .setContentTitle("📌 Reminder for " + reminder.getPename())
                .setContentText(reminder.getRemtype() + " at " + "📅 " +formattedDateTime)
//                .setStyle(new NotificationCompat.BigTextStyle().bigText(reminder.getRemnotes()))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        // Show Notification
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }

    // ✅ **Method to Format Date and Time Correctly**
    private String formatDateTime(String rawDate, String rawTime) {
        try {
            // Parsing the received date (yyyy-MM-dd) and time (HH:mm) format
            SimpleDateFormat inputDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat inputTimeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
            SimpleDateFormat outputDateFormat = new SimpleDateFormat("MM-dd-yyyy", Locale.getDefault());
            SimpleDateFormat outputTimeFormat = new SimpleDateFormat("hh:mm a", Locale.getDefault()); // 12-hour format

            return outputDateFormat.format(inputDateFormat.parse(rawDate)) + " " +
                    outputTimeFormat.format(inputTimeFormat.parse(rawTime));

        } catch (ParseException e) {
            e.printStackTrace();
            return rawDate + " " + rawTime; // Fallback in case of error
        }
    }
}
