package com.icuzambia.eduplan.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.icuzambia.eduplan.model.Exam;

import java.util.List;

@Dao
public interface ExamDao {
    @Insert
    long insertExam(Exam exam);
    
    @Update
    void updateExam(Exam exam);
    
    @Delete
    void deleteExam(Exam exam);
    
    @Query("SELECT * FROM exams ORDER BY examDate ASC")
    List<Exam> getAllExams();
    
    @Query("SELECT * FROM exams WHERE subjectId = :subjectId ORDER BY examDate ASC")
    List<Exam> getExamsBySubject(int subjectId);
    
    @Query("SELECT * FROM exams WHERE id = :id")
    Exam getExamById(int id);
    
    @Query("SELECT * FROM exams WHERE examDate > :currentTime ORDER BY examDate ASC")
    List<Exam> getUpcomingExams(long currentTime);
    
    @Query("UPDATE exams SET notificationSent = :sent WHERE id = :id")
    void updateNotificationStatus(int id, boolean sent);
    
    @Query("DELETE FROM exams")
    void deleteAllExams();
}
