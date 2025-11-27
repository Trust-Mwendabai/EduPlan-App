package com.icuzambia.eduplan.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.icuzambia.eduplan.model.Assignment;
import com.icuzambia.eduplan.model.Exam;
import com.icuzambia.eduplan.model.StudySession;
import com.icuzambia.eduplan.model.Subject;

@Database(entities = {Subject.class, StudySession.class, Exam.class, Assignment.class}, version = 1, exportSchema = false)
public abstract class EduPlanDatabase extends RoomDatabase {
    
    public abstract SubjectDao subjectDao();
    public abstract StudySessionDao studySessionDao();
    public abstract ExamDao examDao();
    public abstract AssignmentDao assignmentDao();
    
    private static volatile EduPlanDatabase INSTANCE;
    
    public static EduPlanDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (EduPlanDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            EduPlanDatabase.class, "eduplan_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
