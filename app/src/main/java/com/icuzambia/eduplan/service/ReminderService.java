package com.icuzambia.eduplan.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import androidx.annotation.Nullable;

import com.icuzambia.eduplan.database.EduPlanDatabase;
import com.icuzambia.eduplan.model.Assignment;
import com.icuzambia.eduplan.model.Exam;
import com.icuzambia.eduplan.util.NotificationHelper;

import java.util.List;

public class ReminderService extends Service {
    
    private EduPlanDatabase database;
    private NotificationHelper notificationHelper;
    
    @Override
    public void onCreate() {
        super.onCreate();
        database = EduPlanDatabase.getInstance(this);
        notificationHelper = new NotificationHelper(this);
    }
    
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        checkAndSendReminders();
        return START_STICKY;
    }
    
    private void checkAndSendReminders() {
        new Thread(() -> {
            long currentTime = System.currentTimeMillis();
            
            // Check exams
            List<Exam> upcomingExams = database.examDao().getUpcomingExams(currentTime);
            for (Exam exam : upcomingExams) {
                if (!exam.notificationSent && exam.getDaysUntilExam() <= 7) {
                    notificationHelper.showExamReminder(exam);
                    exam.notificationSent = true;
                    database.examDao().updateExam(exam);
                }
            }
            
            // Check assignments
            List<Assignment> upcomingAssignments = database.assignmentDao().getUpcomingAssignments(currentTime);
            for (Assignment assignment : upcomingAssignments) {
                if (!assignment.reminderSent && assignment.getDaysUntilDue() <= 3) {
                    notificationHelper.showAssignmentReminder(assignment);
                    assignment.reminderSent = true;
                    database.assignmentDao().updateAssignment(assignment);
                }
            }
        }).start();
    }
    
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
