package com.icuzambia.eduplan.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.icuzambia.eduplan.database.EduPlanDatabase;
import com.icuzambia.eduplan.model.Assignment;
import com.icuzambia.eduplan.model.Exam;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DashboardViewModel extends AndroidViewModel {

    private EduPlanDatabase database;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private final Application application;

    private final MutableLiveData<Integer> subjectCount = new MutableLiveData<>();
    private final MutableLiveData<Exam> nextExam = new MutableLiveData<>();
    private final MutableLiveData<Assignment> nextAssignment = new MutableLiveData<>();
    private final MutableLiveData<Integer> pendingAssignmentCount = new MutableLiveData<>();

    public DashboardViewModel(@NonNull Application application) {
        super(application);
        this.application = application;
        // Initialize database lazily
        initializeDatabase();
    }

    private void initializeDatabase() {
        try {
            if (database == null) {
                database = EduPlanDatabase.getInstance(application);
            }
        } catch (Exception e) {
            android.util.Log.e("DashboardViewModel", "Error initializing database", e);
        }
    }

    public LiveData<Integer> getSubjectCount() {
        return subjectCount;
    }

    public LiveData<Exam> getNextExam() {
        return nextExam;
    }

    public LiveData<Assignment> getNextAssignment() {
        return nextAssignment;
    }

    public LiveData<Integer> getPendingAssignmentCount() {
        return pendingAssignmentCount;
    }

    public void loadDashboardData() {
        executorService.execute(() -> {
            try {
                // Fetch subject count
                int count = database.subjectDao().getSubjectCount();
                subjectCount.postValue(count);

                // Fetch next exam
                long currentTime = System.currentTimeMillis();
                List<Exam> upcomingExams = database.examDao().getUpcomingExams(currentTime);
                if (upcomingExams != null && !upcomingExams.isEmpty()) {
                    nextExam.postValue(upcomingExams.get(0));
                } else {
                    nextExam.postValue(null);
                }

                // Fetch next assignment
                List<Assignment> upcomingAssignments = database.assignmentDao().getUpcomingAssignments(currentTime);
                if (upcomingAssignments != null && !upcomingAssignments.isEmpty()) {
                    nextAssignment.postValue(upcomingAssignments.get(0));
                } else {
                    nextAssignment.postValue(null);
                }

                // Fetch pending assignment count
                int pendingCount = database.assignmentDao().getPendingAssignmentCount();
                pendingAssignmentCount.postValue(pendingCount);
            } catch (Exception e) {
                // Log error and set default values
                e.printStackTrace();
                subjectCount.postValue(0);
                nextExam.postValue(null);
                nextAssignment.postValue(null);
                pendingAssignmentCount.postValue(0);
            }
        });
    }
}
