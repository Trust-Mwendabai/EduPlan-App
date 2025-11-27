package com.icuzambia.eduplan.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.icuzambia.eduplan.R;
import com.icuzambia.eduplan.adapter.SubjectAdapter;
import com.icuzambia.eduplan.database.EduPlanDatabase;
import com.icuzambia.eduplan.model.Subject;

import java.util.ArrayList;
import java.util.List;

public class SubjectManagerActivity extends AppCompatActivity {
    
    private EduPlanDatabase database;
    private RecyclerView subjectsRecyclerView;
    private SubjectAdapter adapter;
    private List<Subject> subjects;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_manager);
        
        database = EduPlanDatabase.getInstance(this);
        
        initializeViews();
        setupToolbar();
        loadSubjects();
        setupAddSubjectButton();
    }
    
    private void initializeViews() {
        subjectsRecyclerView = findViewById(R.id.subjects_recycler);
        subjectsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        subjects = new ArrayList<>();
        adapter = new SubjectAdapter(subjects, this::onSubjectDelete);
        subjectsRecyclerView.setAdapter(adapter);
    }
    
    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }
    
    private void setupAddSubjectButton() {
        FloatingActionButton addSubjectBtn = findViewById(R.id.btn_add_subject);
        addSubjectBtn.setOnClickListener(v -> showAddSubjectDialog());
    }
    
    private void showAddSubjectDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Subject");
        
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        
        EditText subjectNameEdit = new EditText(this);
        subjectNameEdit.setHint("Subject Name");
        layout.addView(subjectNameEdit);
        
        builder.setView(layout);
        builder.setPositiveButton("Add", (dialog, which) -> {
            addSubject(subjectNameEdit.getText().toString());
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    
    private void addSubject(String subjectName) {
        if (subjectName.isEmpty()) {
            Toast.makeText(this, "Please enter subject name", Toast.LENGTH_SHORT).show();
            return;
        }
        
        new Thread(() -> {
            Subject subject = new Subject(subjectName, "#2196F3");
            database.subjectDao().insertSubject(subject);
            runOnUiThread(this::loadSubjects);
            runOnUiThread(() -> Toast.makeText(this, "Subject added successfully", Toast.LENGTH_SHORT).show());
        }).start();
    }
    
    private void loadSubjects() {
        new Thread(() -> {
            subjects.clear();
            subjects.addAll(database.subjectDao().getAllSubjects());
            runOnUiThread(() -> adapter.notifyDataSetChanged());
        }).start();
    }
    
    private void onSubjectDelete(Subject subject) {
        new Thread(() -> {
            database.subjectDao().deleteSubject(subject);
            runOnUiThread(this::loadSubjects);
        }).start();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        loadSubjects();
    }
}
