package com.icuzambia.eduplan.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.icuzambia.eduplan.model.Subject;

import java.util.List;

@Dao
public interface SubjectDao {
    @Insert
    long insertSubject(Subject subject);
    
    @Update
    void updateSubject(Subject subject);
    
    @Delete
    void deleteSubject(Subject subject);
    
    @Query("SELECT * FROM subjects ORDER BY name ASC")
    List<Subject> getAllSubjects();
    
    @Query("SELECT COUNT(*) FROM subjects")
    int getSubjectCount();
    
    @Query("SELECT * FROM subjects WHERE id = :id")
    Subject getSubjectById(int id);
    
    @Query("DELETE FROM subjects")
    void deleteAllSubjects();
}
