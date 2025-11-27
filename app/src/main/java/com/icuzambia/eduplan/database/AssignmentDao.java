package com.icuzambia.eduplan.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.icuzambia.eduplan.model.Assignment;

import java.util.List;

@Dao
public interface AssignmentDao {
    @Insert
    long insertAssignment(Assignment assignment);
    
    @Update
    void updateAssignment(Assignment assignment);
    
    @Delete
    void deleteAssignment(Assignment assignment);
    
    @Query("SELECT * FROM assignments ORDER BY dueDate ASC")
    List<Assignment> getAllAssignments();
    
    @Query("SELECT * FROM assignments WHERE subjectId = :subjectId ORDER BY dueDate ASC")
    List<Assignment> getAssignmentsBySubject(int subjectId);
    
    @Query("SELECT * FROM assignments WHERE id = :id")
    Assignment getAssignmentById(int id);
    
    @Query("SELECT * FROM assignments WHERE completed = 0 ORDER BY dueDate ASC")
    List<Assignment> getPendingAssignments();
    
    @Query("SELECT COUNT(*) FROM assignments WHERE completed = 0")
    int getPendingAssignmentCount();
    
    @Query("SELECT * FROM assignments WHERE dueDate > :currentTime AND completed = 0 ORDER BY dueDate ASC")
    List<Assignment> getUpcomingAssignments(long currentTime);
    
    @Query("UPDATE assignments SET completed = :completed WHERE id = :id")
    void updateAssignmentCompletion(int id, boolean completed);
    
    @Query("UPDATE assignments SET reminderSent = :sent WHERE id = :id")
    void updateReminderStatus(int id, boolean sent);
    
    @Query("DELETE FROM assignments")
    void deleteAllAssignments();
}
