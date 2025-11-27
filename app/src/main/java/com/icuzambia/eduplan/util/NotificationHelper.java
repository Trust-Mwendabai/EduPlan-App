package com.icuzambia.eduplan.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;

import com.icuzambia.eduplan.MainActivity;
import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.model.Assignment;
import com.icuzambia.eduplan.model.Exam;

public class NotificationHelper {
    
    private static final String CHANNEL_ID_EXAM = "exam_reminders";
    private static final String CHANNEL_ID_ASSIGNMENT = "assignment_reminders";
    private static final int EXAM_NOTIFICATION_ID = 1;
    private static final int ASSIGNMENT_NOTIFICATION_ID = 2;
    
    private Context context;
    private NotificationManager notificationManager;
    
    public NotificationHelper(Context context) {
        this.context = context;
        this.notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        createNotificationChannels();
    }
    
    private void createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel examChannel = new NotificationChannel(
                    CHANNEL_ID_EXAM,
                    "Exam Reminders",
                    NotificationManager.IMPORTANCE_HIGH
            );
            examChannel.setDescription("Reminders for upcoming exams");
            notificationManager.createNotificationChannel(examChannel);
            
            NotificationChannel assignmentChannel = new NotificationChannel(
                    CHANNEL_ID_ASSIGNMENT,
                    "Assignment Reminders",
                    NotificationManager.IMPORTANCE_HIGH
            );
            assignmentChannel.setDescription("Reminders for upcoming assignments");
            notificationManager.createNotificationChannel(assignmentChannel);
        }
    }
    
    public void showExamReminder(Exam exam) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        
        long daysUntil = exam.getDaysUntilExam();
        String message = exam.name + " in " + daysUntil + " days";
        
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID_EXAM)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("Exam Reminder")
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH);
        
        notificationManager.notify(EXAM_NOTIFICATION_ID, builder.build());
    }
    
    public void showAssignmentReminder(Assignment assignment) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        
        long daysUntil = assignment.getDaysUntilDue();
        String message = assignment.title + " due in " + daysUntil + " days";
        
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID_ASSIGNMENT)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("Assignment Reminder")
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH);
        
        notificationManager.notify(ASSIGNMENT_NOTIFICATION_ID, builder.build());
    }
}
