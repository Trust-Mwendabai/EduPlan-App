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
import com.icuzambia.eduplan.adapter.AssignmentAdapter;
import com.icuzambia.eduplan.database.EduPlanDatabase;
import com.icuzambia.eduplan.model.Assignment;
import com.icuzambia.eduplan.model.Subject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class AssignmentActivity extends AppCompatActivity {
    
    private EduPlanDatabase database;
    private RecyclerView assignmentsRecyclerView;
    private AssignmentAdapter adapter;
    private List<Assignment> assignments;
    private Handler countdownHandler;
    private Runnable countdownRunnable;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assignment);
        
        database = EduPlanDatabase.getInstance(this);
        
        initializeViews();
        setupToolbar();
        loadAssignments();
        setupAddAssignmentButton();
        startCountdownUpdates();
    }
    
    private void initializeViews() {
        assignmentsRecyclerView = findViewById(R.id.assignments_recycler);
        assignmentsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        assignments = new ArrayList<>();
        adapter = new AssignmentAdapter(assignments, this::onAssignmentClick, this::onAssignmentDelete);
        assignmentsRecyclerView.setAdapter(adapter);
    }
    
    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }
    
    private void setupAddAssignmentButton() {
        FloatingActionButton addAssignmentBtn = findViewById(R.id.btn_add_assignment);
        addAssignmentBtn.setOnClickListener(v -> showAddAssignmentDialog());
    }
    
    private void showAddAssignmentDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Assignment");
        
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        
        // Subject spinner
        Spinner subjectSpinner = new Spinner(this);
        loadSubjectsIntoSpinner(subjectSpinner);
        layout.addView(subjectSpinner);
        
        // Assignment title
        EditText titleEdit = new EditText(this);
        titleEdit.setHint("Assignment Title");
        layout.addView(titleEdit);
        
        // Description
        EditText descriptionEdit = new EditText(this);
        descriptionEdit.setHint("Description (optional)");
        layout.addView(descriptionEdit);
        
        // Due date with icon
        android.widget.LinearLayout dateLayout = new android.widget.LinearLayout(this);
        dateLayout.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        dateLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);
        
        android.widget.ImageView calendarIcon = new android.widget.ImageView(this);
        calendarIcon.setImageResource(R.drawable.ic_calendar);
        calendarIcon.setColorFilter(getResources().getColor(R.color.colorWarning));
        android.widget.LinearLayout.LayoutParams iconParams = new android.widget.LinearLayout.LayoutParams(48, 48);
        iconParams.setMargins(0, 0, 16, 0);
        calendarIcon.setLayoutParams(iconParams);
        dateLayout.addView(calendarIcon);
        
        EditText dueDateEdit = new EditText(this);
        dueDateEdit.setHint("Select Due Date");
        dueDateEdit.setClickable(true);
        dueDateEdit.setFocusable(false);
        dueDateEdit.setOnClickListener(v -> showDatePickerDialog(dueDateEdit));
        android.widget.LinearLayout.LayoutParams dateParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        dueDateEdit.setLayoutParams(dateParams);
        dateLayout.addView(dueDateEdit);
        layout.addView(dateLayout);
        
        builder.setView(layout);
        builder.setPositiveButton("Add", (dialog, which) -> {
            addAssignment(subjectSpinner, titleEdit, descriptionEdit, dueDateEdit);
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    
    private void showDatePickerDialog(EditText dateEdit) {
        try {
            MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select Due Date")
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
                    Toast.makeText(AssignmentActivity.this, "Error setting date: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });

            datePicker.addOnNegativeButtonClickListener(v -> {
                // User cancelled
            });

            datePicker.addOnCancelListener(v -> {
                // Dialog cancelled
            });

            if (!isFinishing() && getSupportFragmentManager() != null) {
                datePicker.show(getSupportFragmentManager(), "ASSIGNMENT_DATE_PICKER");
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error opening date picker: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            android.util.Log.e("AssignmentActivity", "Date picker error", e);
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
    
    private void addAssignment(Spinner subjectSpinner, EditText titleEdit, 
                               EditText descriptionEdit, EditText dueDateEdit) {
        new Thread(() -> {
            try {
                List<Subject> subjects = database.subjectDao().getAllSubjects();
                if (subjects.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(this, "Please add a subject first", Toast.LENGTH_SHORT).show());
                    return;
                }
                
                Subject selectedSubject = subjects.get(subjectSpinner.getSelectedItemPosition());
                String title = titleEdit.getText().toString();
                String description = descriptionEdit.getText().toString();
                String dueDateStr = dueDateEdit.getText().toString();
                
                if (title.isEmpty() || dueDateStr.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show());
                    return;
                }
                
                long dueDate = parseDate(dueDateStr);
                Assignment assignment = new Assignment(selectedSubject.id, title, description, dueDate);
                database.assignmentDao().insertAssignment(assignment);
                
                runOnUiThread(this::loadAssignments);
                runOnUiThread(() -> Toast.makeText(this, "Assignment added successfully", Toast.LENGTH_SHORT).show());
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error adding assignment", Toast.LENGTH_SHORT).show());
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
    
    private void loadAssignments() {
        new Thread(() -> {
            assignments.clear();
            assignments.addAll(database.assignmentDao().getAllAssignments());
            runOnUiThread(() -> adapter.notifyDataSetChanged());
        }).start();
    }
    
    private void onAssignmentClick(Assignment assignment) {
        new Thread(() -> {
            assignment.completed = !assignment.completed;
            database.assignmentDao().updateAssignment(assignment);
            runOnUiThread(this::loadAssignments);
        }).start();
    }
    
    private void onAssignmentDelete(Assignment assignment) {
        new Thread(() -> {
            database.assignmentDao().deleteAssignment(assignment);
            runOnUiThread(this::loadAssignments);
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
        loadAssignments();
        startCountdownUpdates();
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        stopCountdownUpdates();
    }
}
