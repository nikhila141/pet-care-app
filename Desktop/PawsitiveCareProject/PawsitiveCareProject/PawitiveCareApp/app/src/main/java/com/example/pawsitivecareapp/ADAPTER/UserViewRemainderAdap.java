package com.example.pawsitivecareapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.example.pawsitivecareapp.USER.ReminderWorker;
import com.example.pawsitivecareapp.Common.PawCareModel;
import com.example.pawsitivecareapp.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class UserViewRemainderAdap extends ArrayAdapter<PawCareModel> {

    Activity context;
    List<PawCareModel> list;

    public UserViewRemainderAdap(Activity context, List<PawCareModel> list) {
        super(context, R.layout.activity_user_view_remainder_adap, list);
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_user_view_remainder_adap, null, true);

        TextView petna = view.findViewById(R.id.notification_pet_name);
        TextView remtype = view.findViewById(R.id.notification_reminder_type);
        TextView remdate = view.findViewById(R.id.notification_reminder_date);
        TextView remtime = view.findViewById(R.id.notification_reminder_time);
        TextView notes = view.findViewById(R.id.notification_notes);

        String petName = list.get(position).getPename();
        String reminderType = list.get(position).getRemtype();
        String rawReminderDate = list.get(position).getRemdate();  // Original format from DB
        String rawReminderTime = list.get(position).getRemtime();  // Original format from DB
        String reminderNotes = list.get(position).getRemnotes();

        // Convert date and time to required format
        String formattedDate = formatDate(rawReminderDate);

        petna.setText("🐾 Pet Name: " + petName);
        remtype.setText("📌 " + reminderType);
        remdate.setText("📅 " + formattedDate);
        remtime.setText("⏰ " + rawReminderTime);
        notes.setText("📝 Notes: " + reminderNotes);

        // Schedule the reminder notification
        scheduleReminder(context, petName, reminderType, formattedDate, rawReminderTime, reminderNotes);

        return view;
    }

    // Function to format date from yyyy-MM-dd to MM-dd-yyyy
    private String formatDate(String inputDate) {
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            SimpleDateFormat outputFormat = new SimpleDateFormat("MM-dd-yyyy", Locale.getDefault());
            return outputFormat.format(inputFormat.parse(inputDate));
        } catch (Exception e) {
            e.printStackTrace();
            return inputDate; // Return original if error occurs
        }
    }


    private void scheduleReminder(Context context, String petName, String remType, String remDate, String remTime, String notes) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy hh:mm a", Locale.getDefault());
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(sdf.parse(remDate + " " + remTime));

            long delay = calendar.getTimeInMillis() - System.currentTimeMillis();
            if (delay <= 0) return;  // Ignore past reminders

            Data data = new Data.Builder()
                    .putString("pet_name", petName)
                    .putString("reminder_type", remType)
                    .putString("reminder_time", remTime)
                    .putString("additional_notes", notes)
                    .build();

            OneTimeWorkRequest workRequest = new OneTimeWorkRequest.Builder(ReminderWorker.class)
                    .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                    .setInputData(data)
                    .build();

            WorkManager.getInstance(context).enqueue(workRequest);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
