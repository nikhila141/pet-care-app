package com.example.pawsitivecareapp.USER;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.example.pawsitivecareapp.R;

public class ReminderReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String petName = intent.getStringExtra("pet_name");
        String reminderType = intent.getStringExtra("reminder_type");
        String reminderDate = intent.getStringExtra("reminder_date");
        String reminderTime = intent.getStringExtra("reminder_time");
        String notes = intent.getStringExtra("additional_notes");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Pet Reminder Channel";
            String description = "Channel for Pet Reminders";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel("PET_REMINDER_CHANNEL", name, importance);
            channel.setDescription(description);

            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "PET_REMINDER_CHANNEL")
                .setSmallIcon(R.drawable.logopaw)
                .setContentTitle("Reminder for " + petName)
                .setContentText(reminderType + " at " + reminderTime + " on " + reminderDate)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(notes))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }
}
