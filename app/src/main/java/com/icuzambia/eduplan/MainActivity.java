package com.icuzambia.eduplan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.icuzambia.eduplan.viewmodel.DashboardViewModel;

import androidx.appcompat.app.AppCompatActivity;

import com.icuzambia.eduplan.ui.AboutActivity;
import com.icuzambia.eduplan.ui.StudyTipsActivity;
import com.icuzambia.eduplan.ui.AssignmentActivity;
import com.icuzambia.eduplan.ui.ExamCountdownActivity;
import com.icuzambia.eduplan.ui.SubjectManagerActivity;
import com.icuzambia.eduplan.ui.TimetableActivity;

public class MainActivity extends AppCompatActivity {

    private DashboardViewModel dashboardViewModel;
    private Handler countdownHandler;
    private Runnable countdownRunnable;
    private TextView nextExamText;
    private TextView nextAssignmentText;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle("EduPlan Dashboard");
                }
            }

            // Initialize ViewModel
            dashboardViewModel = new ViewModelProvider(this).get(DashboardViewModel.class);

            // Setup Observers
            setupDashboardObservers();
            
            // Set up bottom navigation button listeners
            View btnSubjects = findViewById(R.id.btn_subjects);
            if (btnSubjects != null) {
                btnSubjects.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, SubjectManagerActivity.class)));
            }
            
            View btnTimetable = findViewById(R.id.btn_timetable);
            if (btnTimetable != null) {
                btnTimetable.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, TimetableActivity.class)));
            }
            
            View btnExam = findViewById(R.id.btn_exam);
            if (btnExam != null) {
                btnExam.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, ExamCountdownActivity.class)));
            }
            
            View btnAssignment = findViewById(R.id.btn_assignment);
            if (btnAssignment != null) {
                btnAssignment.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, AssignmentActivity.class)));
            }

            // Set up quick action button listeners
            View quickActionAddSubject = findViewById(R.id.quick_action_add_subject);
            if (quickActionAddSubject != null) {
                quickActionAddSubject.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, SubjectManagerActivity.class)));
            }

            View quickActionAddSession = findViewById(R.id.quick_action_add_session);
            if (quickActionAddSession != null) {
                quickActionAddSession.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, TimetableActivity.class)));
            }

            View quickActionAddExam = findViewById(R.id.quick_action_add_exam);
            if (quickActionAddExam != null) {
                quickActionAddExam.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, ExamCountdownActivity.class)));
            }

            View quickActionAddAssignment = findViewById(R.id.quick_action_add_assignment);
            if (quickActionAddAssignment != null) {
                quickActionAddAssignment.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, AssignmentActivity.class)));
            }

            View quickActionAbout = findViewById(R.id.quick_action_about);
            if (quickActionAbout != null) {
                quickActionAbout.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, AboutActivity.class)));
            }

            View quickActionStudyTips = findViewById(R.id.quick_action_study_tips);
            if (quickActionStudyTips != null) {
                quickActionStudyTips.setOnClickListener(v -> 
                    startActivity(new Intent(MainActivity.this, StudyTipsActivity.class)));
            }

            // Store references for countdown updates
            nextExamText = findViewById(R.id.text_next_exam);
            nextAssignmentText = findViewById(R.id.text_next_assignment);

            // Start countdown timer
            startCountdownUpdates();
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error in onCreate", e);
            throw e;
        }
    }

    private void setupDashboardObservers() {
        final TextView subjectCountText = findViewById(R.id.text_subject_count);
        final TextView nextExamText = findViewById(R.id.text_next_exam);
        final TextView nextAssignmentText = findViewById(R.id.text_next_assignment);
        final TextView pendingAssignmentsText = findViewById(R.id.text_pending_assignments);

        if (subjectCountText != null) {
            dashboardViewModel.getSubjectCount().observe(this, count -> {
                if (count != null) {
                    subjectCountText.setText(String.valueOf(count));
                }
            });
        }

        if (pendingAssignmentsText != null) {
            dashboardViewModel.getPendingAssignmentCount().observe(this, count -> {
                if (count != null) {
                    pendingAssignmentsText.setText(String.valueOf(count));
                }
            });
        }

        if (nextExamText != null) {
            dashboardViewModel.getNextExam().observe(this, exam -> {
                if (exam != null) {
                    String countdown = exam.getDetailedCountdown();
                    nextExamText.setText(String.format("%s - %s", exam.name, countdown));
                } else {
                    nextExamText.setText("No upcoming exams");
                }
            });
        }

        if (nextAssignmentText != null) {
            dashboardViewModel.getNextAssignment().observe(this, assignment -> {
                if (assignment != null) {
                    nextAssignmentText.setText(String.format("%s - %d days", assignment.title, assignment.getDaysUntilDue()));
                } else {
                    nextAssignmentText.setText("No upcoming assignments");
                }
            });
        }
    }

    private void startCountdownUpdates() {
        countdownHandler = new Handler();
        countdownRunnable = new Runnable() {
            @Override
            public void run() {
                updateCountdownDisplay();
                countdownHandler.postDelayed(this, 1000); // Update every second
            }
        };
        countdownHandler.post(countdownRunnable);
    }

    private void updateCountdownDisplay() {
        if (nextExamText != null && dashboardViewModel.getNextExam().getValue() != null) {
            try {
                com.icuzambia.eduplan.model.Exam exam = dashboardViewModel.getNextExam().getValue();
                if (exam != null) {
                    String countdown = exam.getDetailedCountdown();
                    nextExamText.setText(String.format("%s - %s", exam.name, countdown));
                }
            } catch (Exception e) {
                android.util.Log.e("MainActivity", "Error updating exam countdown", e);
            }
        }

        if (nextAssignmentText != null && dashboardViewModel.getNextAssignment().getValue() != null) {
            try {
                com.icuzambia.eduplan.model.Assignment assignment = dashboardViewModel.getNextAssignment().getValue();
                if (assignment != null) {
                    nextAssignmentText.setText(String.format("%s - %d days", assignment.title, assignment.getDaysUntilDue()));
                }
            } catch (Exception e) {
                android.util.Log.e("MainActivity", "Error updating assignment countdown", e);
            }
        }
    }

    private void stopCountdownUpdates() {
        if (countdownHandler != null && countdownRunnable != null) {
            countdownHandler.removeCallbacks(countdownRunnable);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data every time the activity is shown
        dashboardViewModel.loadDashboardData();
        startCountdownUpdates();
    }

    @Override
    protected void onPause() {
        super.onPause();
        stopCountdownUpdates();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
