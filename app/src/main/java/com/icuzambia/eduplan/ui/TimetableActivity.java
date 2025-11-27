package com.icuzambia.eduplan.ui;

import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.adapter.StudySessionAdapter;
import com.icuzambia.eduplan.database.EduPlanDatabase;
import com.icuzambia.eduplan.model.StudySession;
import com.icuzambia.eduplan.model.Subject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class TimetableActivity extends AppCompatActivity {
    
    private EduPlanDatabase database;
    private RecyclerView sessionsRecyclerView;
    private StudySessionAdapter adapter;
    private List<StudySession> sessions;
    
    private EditText startTimeEdit;
    private EditText endTimeEdit;
    private Spinner subjectSpinner;
    private Spinner daySpinner;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timetable);
        
        database = EduPlanDatabase.getInstance(this);
        
        initializeViews();
        setupToolbar();
        loadSessions();
        setupAddSessionButton();
    }
    
    private void initializeViews() {
        sessionsRecyclerView = findViewById(R.id.sessions_recycler);
        sessionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        sessions = new ArrayList<>();
        adapter = new StudySessionAdapter(sessions, this::onSessionClick);
        sessionsRecyclerView.setAdapter(adapter);
    }
    
    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }
    
    private void setupAddSessionButton() {
        FloatingActionButton addSessionBtn = findViewById(R.id.btn_add_session);
        addSessionBtn.setOnClickListener(v -> showAddSessionDialog());
    }
    
    private void showAddSessionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Study Session");
        
        // Create dialog layout
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        
        // Subject spinner
        subjectSpinner = new Spinner(this);
        loadSubjectsIntoSpinner();
        layout.addView(subjectSpinner);
        
        // Day spinner
        daySpinner = new Spinner(this);
        ArrayAdapter<CharSequence> dayAdapter = ArrayAdapter.createFromResource(this,
                R.array.days_of_week, android.R.layout.simple_spinner_item);
        dayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        daySpinner.setAdapter(dayAdapter);
        layout.addView(daySpinner);
        
        // Start time with icon
        android.widget.LinearLayout startLayout = new android.widget.LinearLayout(this);
        startLayout.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        startLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);
        
        android.widget.ImageView clockIcon1 = new android.widget.ImageView(this);
        clockIcon1.setImageResource(R.drawable.ic_clock);
        clockIcon1.setColorFilter(getResources().getColor(R.color.colorPrimary));
        android.widget.LinearLayout.LayoutParams iconParams = new android.widget.LinearLayout.LayoutParams(48, 48);
        iconParams.setMargins(0, 0, 16, 0);
        clockIcon1.setLayoutParams(iconParams);
        startLayout.addView(clockIcon1);
        
        startTimeEdit = new EditText(this);
        startTimeEdit.setHint("Select Start Time");
        startTimeEdit.setClickable(true);
        startTimeEdit.setFocusable(false);
        startTimeEdit.setOnClickListener(v -> showTimePickerDialog(startTimeEdit));
        android.widget.LinearLayout.LayoutParams timeParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        startTimeEdit.setLayoutParams(timeParams);
        startLayout.addView(startTimeEdit);
        layout.addView(startLayout);
        
        // End time with icon
        android.widget.LinearLayout endLayout = new android.widget.LinearLayout(this);
        endLayout.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        endLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);
        
        android.widget.ImageView clockIcon2 = new android.widget.ImageView(this);
        clockIcon2.setImageResource(R.drawable.ic_clock);
        clockIcon2.setColorFilter(getResources().getColor(R.color.colorPrimary));
        clockIcon2.setLayoutParams(iconParams);
        endLayout.addView(clockIcon2);
        
        endTimeEdit = new EditText(this);
        endTimeEdit.setHint("Select End Time");
        endTimeEdit.setClickable(true);
        endTimeEdit.setFocusable(false);
        endTimeEdit.setOnClickListener(v -> showTimePickerDialog(endTimeEdit));
        endTimeEdit.setLayoutParams(timeParams);
        endLayout.addView(endTimeEdit);
        layout.addView(endLayout);
        
        builder.setView(layout);
        builder.setPositiveButton("Add", (dialog, which) -> addSession());
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    
    private void showTimePickerDialog(EditText timeEdit) {
        try {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);
            
            // Use Material Time Picker for better UX
            com.google.android.material.timepicker.MaterialTimePicker picker =
                    new com.google.android.material.timepicker.MaterialTimePicker.Builder()
                            .setTimeFormat(com.google.android.material.timepicker.TimeFormat.CLOCK_24H)
                            .setHour(hour)
                            .setMinute(minute)
                            .setTitleText("Select Time")
                            .build();
            
            picker.addOnPositiveButtonClickListener(dialog -> {
                try {
                    int selectedHour = picker.getHour();
                    int selectedMinute = picker.getMinute();
                    String time = String.format("%02d:%02d", selectedHour, selectedMinute);
                    timeEdit.setText(time);
                } catch (Exception e) {
                    Toast.makeText(TimetableActivity.this, "Error setting time: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });

            picker.addOnNegativeButtonClickListener(v -> {
                // User cancelled
            });

            picker.addOnCancelListener(v -> {
                // Dialog cancelled
            });
            
            if (!isFinishing() && getSupportFragmentManager() != null) {
                picker.show(getSupportFragmentManager(), "TIME_PICKER");
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error opening time picker: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            android.util.Log.e("TimetableActivity", "Time picker error", e);
        }
    }
    
    private void loadSubjectsIntoSpinner() {
        new Thread(() -> {
            List<Subject> subjects = database.subjectDao().getAllSubjects();
            runOnUiThread(() -> {
                List<String> subjectNames = new ArrayList<>();
                for (Subject subject : subjects) {
                    subjectNames.add(subject.name);
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item, subjectNames);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                subjectSpinner.setAdapter(adapter);
            });
        }).start();
    }
    
    private void addSession() {
        new Thread(() -> {
            try {
                List<Subject> subjects = database.subjectDao().getAllSubjects();
                if (subjects.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(this, "Please add a subject first", Toast.LENGTH_SHORT).show());
                    return;
                }
                
                Subject selectedSubject = subjects.get(subjectSpinner.getSelectedItemPosition());
                String day = daySpinner.getSelectedItem().toString();
                String startTime = startTimeEdit.getText().toString();
                String endTime = endTimeEdit.getText().toString();
                
                if (startTime.isEmpty() || endTime.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(this, "Please select times", Toast.LENGTH_SHORT).show());
                    return;
                }
                
                int duration = calculateDuration(startTime, endTime);
                StudySession session = new StudySession(selectedSubject.id, day, startTime, endTime, duration);
                database.studySessionDao().insertSession(session);
                
                runOnUiThread(this::loadSessions);
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error adding session", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
    
    private int calculateDuration(String startTime, String endTime) {
        try {
            String[] startParts = startTime.split(":");
            String[] endParts = endTime.split(":");
            
            int startHour = Integer.parseInt(startParts[0]);
            int startMin = Integer.parseInt(startParts[1]);
            int endHour = Integer.parseInt(endParts[0]);
            int endMin = Integer.parseInt(endParts[1]);
            
            int startTotalMin = startHour * 60 + startMin;
            int endTotalMin = endHour * 60 + endMin;
            
            return endTotalMin - startTotalMin;
        } catch (Exception e) {
            return 0;
        }
    }
    
    private void loadSessions() {
        new Thread(() -> {
            sessions.clear();
            sessions.addAll(database.studySessionDao().getAllSessions());
            runOnUiThread(() -> adapter.notifyDataSetChanged());
        }).start();
    }
    
    private void onSessionClick(StudySession session) {
        new Thread(() -> {
            session.completed = !session.completed;
            database.studySessionDao().updateSession(session);
            runOnUiThread(this::loadSessions);
        }).start();
    }
}
