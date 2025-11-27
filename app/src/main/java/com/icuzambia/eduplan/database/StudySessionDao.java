package com.icuzambia.eduplan.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.icuzambia.eduplan.model.StudySession;

import java.util.List;

@Dao
public interface StudySessionDao {
    @Insert
    long insertSession(StudySession session);
    
    @Update
    void updateSession(StudySession session);
    
    @Delete
    void deleteSession(StudySession session);
    
    @Query("SELECT * FROM study_sessions ORDER BY dayOfWeek, startTime")
    List<StudySession> getAllSessions();
    
    @Query("SELECT * FROM study_sessions WHERE subjectId = :subjectId ORDER BY dayOfWeek, startTime")
    List<StudySession> getSessionsBySubject(int subjectId);
    
    @Query("SELECT * FROM study_sessions WHERE dayOfWeek = :dayOfWeek ORDER BY startTime")
    List<StudySession> getSessionsByDay(String dayOfWeek);
    
    @Query("SELECT * FROM study_sessions WHERE id = :id")
    StudySession getSessionById(int id);
    
    @Query("UPDATE study_sessions SET completed = :completed WHERE id = :id")
    void updateSessionCompletion(int id, boolean completed);
    
    @Query("DELETE FROM study_sessions")
    void deleteAllSessions();
}
