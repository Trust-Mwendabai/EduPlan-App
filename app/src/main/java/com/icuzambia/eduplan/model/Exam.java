package com.icuzambia.eduplan.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "exams",
        foreignKeys = @ForeignKey(
                entity = Subject.class,
                parentColumns = "id",
                childColumns = "subjectId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("subjectId"))
public class Exam {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public int subjectId;
    public String name;
    public long examDate;
    public String location;
    public String notes;
    public boolean notificationSent;
    public long createdAt;
    
    @Ignore
    public Exam(int subjectId, String name, long examDate, String location, String notes) {
        this.subjectId = subjectId;
        this.name = name;
        this.examDate = examDate;
        this.location = location;
        this.notes = notes;
        this.notificationSent = false;
        this.createdAt = System.currentTimeMillis();
    }
    
    public Exam() {
    }
    
    public long getDaysUntilExam() {
        long now = System.currentTimeMillis();
        return (examDate - now) / (1000 * 60 * 60 * 24);
    }
    
    public String getDetailedCountdown() {
        long now = System.currentTimeMillis();
        long diff = examDate - now;
        
        if (diff <= 0) {
            return "Exam Over!";
        }
        
        long days = diff / (1000 * 60 * 60 * 24);
        long hours = (diff % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60);
        long minutes = (diff % (1000 * 60 * 60)) / (1000 * 60);
        long seconds = (diff % (1000 * 60)) / 1000;
        
        if (days > 0) {
            return String.format("%dd %02dh %02dm %02ds", days, hours, minutes, seconds);
        } else if (hours > 0) {
            return String.format("%dh %02dm %02ds", hours, minutes, seconds);
        } else {
            return String.format("%dm %02ds", minutes, seconds);
        }
    }
}
