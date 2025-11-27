package com.icuzambia.eduplan.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.adapter.ExamAdapter;
import com.icuzambia.eduplan.database.EduPlanDatabase;
import com.icuzambia.eduplan.model.Exam;
import com.icuzambia.eduplan.model.Subject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class ExamCountdownActivity extends AppCompatActivity {
    
    private EduPlanDatabase database;
    private RecyclerView examsRecyclerView;
    private ExamAdapter adapter;
    private List<Exam> exams;
    private Handler countdownHandler;
    private Runnable countdownRunnable;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_countdown);
        
        database = EduPlanDatabase.getInstance(this);
        
        initializeViews();
        setupToolbar();
        loadExams();
        setupAddExamButton();
        startCountdownUpdates();
    }
    
    private void initializeViews() {
        examsRecyclerView = findViewById(R.id.exams_recycler);
        examsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        exams = new ArrayList<>();
        adapter = new ExamAdapter(exams, this::onExamDelete);
        examsRecyclerView.setAdapter(adapter);
    }
    
    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }
    
    private void setupAddExamButton() {
        FloatingActionButton addExamBtn = findViewById(R.id.btn_add_exam);
        addExamBtn.setOnClickListener(v -> showAddExamDialog());
    }
    
    private void showAddExamDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Exam");
        
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        
        // Subject spinner
        Spinner subjectSpinner = new Spinner(this);
        loadSubjectsIntoSpinner(subjectSpinner);
        layout.addView(subjectSpinner);
        
        // Exam name
        EditText examNameEdit = new EditText(this);
        examNameEdit.setHint("Exam Name");
        layout.addView(examNameEdit);
        
        // Exam date with icon
        android.widget.LinearLayout dateLayout = new android.widget.LinearLayout(this);
        dateLayout.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        dateLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);
        
        android.widget.ImageView calendarIcon = new android.widget.ImageView(this);
        calendarIcon.setImageResource(R.drawable.ic_calendar);
        calendarIcon.setColorFilter(getResources().getColor(R.color.colorDanger));
        android.widget.LinearLayout.LayoutParams iconParams = new android.widget.LinearLayout.LayoutParams(48, 48);
        iconParams.setMargins(0, 0, 16, 0);
        calendarIcon.setLayoutParams(iconParams);
        dateLayout.addView(calendarIcon);
        
        EditText examDateEdit = new EditText(this);
        examDateEdit.setHint("Select Exam Date");
        examDateEdit.setClickable(true);
        examDateEdit.setFocusable(false);
        examDateEdit.setOnClickListener(v -> showDatePickerDialog(examDateEdit));
        android.widget.LinearLayout.LayoutParams dateParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        examDateEdit.setLayoutParams(dateParams);
        dateLayout.addView(examDateEdit);
        layout.addView(dateLayout);
        
        // Location
        EditText locationEdit = new EditText(this);
        locationEdit.setHint("Location (optional)");
        layout.addView(locationEdit);
        
        // Notes
        EditText notesEdit = new EditText(this);
        notesEdit.setHint("Notes (optional)");
        layout.addView(notesEdit);
        
        builder.setView(layout);
        builder.setPositiveButton("Add", (dialog, which) -> {
            addExam(subjectSpinner, examNameEdit, examDateEdit, locationEdit, notesEdit);
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    
    private void showDatePickerDialog(EditText dateEdit) {
        try {
            MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select Exam Date")
                    .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                    .build();

            datePicker.addOnPositiveButtonClickListener(selection -> {
                try {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(selection);
                    String date = String.format("%04d-%02d-%02d", 
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH) + 1,
                            calendar.get(Calendar.DAY_OF_MONTH));
                    dateEdit.setText(date);
                } catch (Exception e) {
                    Toast.makeText(ExamCountdownActivity.this, "Error setting date: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });

            datePicker.addOnNegativeButtonClickListener(v -> {
                // User cancelled
            });

            datePicker.addOnCancelListener(v -> {
                // Dialog cancelled
            });

            if (!isFinishing() && getSupportFragmentManager() != null) {
                datePicker.show(getSupportFragmentManager(), "EXAM_DATE_PICKER");
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error opening date picker: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            android.util.Log.e("ExamCountdownActivity", "Date picker error", e);
        }
    }
    
    private void loadSubjectsIntoSpinner(Spinner spinner) {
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
                spinner.setAdapter(adapter);
            });
        }).start();
    }
    
    private void addExam(Spinner subjectSpinner, EditText examNameEdit, EditText examDateEdit,
                         EditText locationEdit, EditText notesEdit) {
        new Thread(() -> {
            try {
                List<Subject> subjects = database.subjectDao().getAllSubjects();
                if (subjects.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(this, "Please add a subject first", Toast.LENGTH_SHORT).show());
                    return;
                }
                
                Subject selectedSubject = subjects.get(subjectSpinner.getSelectedItemPosition());
                String examName = examNameEdit.getText().toString();
                String examDateStr = examDateEdit.getText().toString();
                String location = locationEdit.getText().toString();
                String notes = notesEdit.getText().toString();
                
                if (examName.isEmpty() || examDateStr.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show());
                    return;
                }
                
                long examDate = parseDate(examDateStr);
                Exam exam = new Exam(selectedSubject.id, examName, examDate, location, notes);
                database.examDao().insertExam(exam);
                
                runOnUiThread(this::loadExams);
                runOnUiThread(() -> Toast.makeText(this, "Exam added successfully", Toast.LENGTH_SHORT).show());
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error adding exam: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
    
    private long parseDate(String dateStr) {
        try {
            String[] parts = dateStr.split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]) - 1;
            int day = Integer.parseInt(parts[2]);
            
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month, day, 0, 0, 0);
            return calendar.getTimeInMillis();
        } catch (Exception e) {
            return System.currentTimeMillis();
        }
    }
    
    private void loadExams() {
        new Thread(() -> {
            exams.clear();
            exams.addAll(database.examDao().getAllExams());
            runOnUiThread(() -> adapter.notifyDataSetChanged());
        }).start();
    }
    
    private void onExamDelete(Exam exam) {
        new Thread(() -> {
            database.examDao().deleteExam(exam);
            runOnUiThread(this::loadExams);
        }).start();
    }
    
    private void startCountdownUpdates() {
        countdownHandler = new Handler();
        countdownRunnable = new Runnable() {
            @Override
            public void run() {
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                countdownHandler.postDelayed(this, 1000); // Update every second
            }
        };
        countdownHandler.post(countdownRunnable);
    }
    
    private void stopCountdownUpdates() {
        if (countdownHandler != null && countdownRunnable != null) {
            countdownHandler.removeCallbacks(countdownRunnable);
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadExams();
        startCountdownUpdates();
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        stopCountdownUpdates();
    }
}
