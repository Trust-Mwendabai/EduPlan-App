package com.icuzambia.eduplan.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "study_sessions",
        foreignKeys = @ForeignKey(
                entity = Subject.class,
                parentColumns = "id",
                childColumns = "subjectId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("subjectId"))
public class StudySession {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public int subjectId;
    public String dayOfWeek;
    public String startTime;
    public String endTime;
    public int durationMinutes;
    public boolean completed;
    public long createdAt;
    
    @Ignore
    public StudySession(int subjectId, String dayOfWeek, String startTime, String endTime, int durationMinutes) {
        this.subjectId = subjectId;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.durationMinutes = durationMinutes;
        this.completed = false;
        this.createdAt = System.currentTimeMillis();
    }
    
    public StudySession() {
    }
}
