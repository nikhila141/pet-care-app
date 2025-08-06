package com.example.pawsitivecareapp.USER;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.example.pawsitivecareapp.R;

public class ReminderWorker extends Worker {

    public ReminderWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        String petName = getInputData().getString("pet_name");
        String reminderType = getInputData().getString("reminder_type");
        String reminderTime = getInputData().getString("reminder_time");
        String notes = getInputData().getString("additional_notes");

        showNotification(petName, reminderType, reminderTime, notes);
        return Result.success();
    }

    private void showNotification(String petName, String reminderType, String reminderTime, String notes) {
        Context context = getApplicationContext();
        String channelId = "PET_REMINDER_CHANNEL";

        // Create Notification Channel
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Pet Reminder Channel";
            String description = "Channel for Pet Reminders";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(channelId, name, importance);
            channel.setDescription(description);
            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }

        // Build Notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, channelId)
                .setSmallIcon(R.drawable.logopaw)  // Ensure this icon exists
                .setContentTitle("Reminder for " + petName)
                .setContentText(reminderType + " at " + reminderTime)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(notes))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true);

        // Show Notification
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }
}
