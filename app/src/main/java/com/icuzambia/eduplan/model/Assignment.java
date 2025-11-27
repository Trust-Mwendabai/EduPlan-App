package com.icuzambia.eduplan.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "assignments",
        foreignKeys = @ForeignKey(
                entity = Subject.class,
                parentColumns = "id",
                childColumns = "subjectId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = @Index("subjectId"))
public class Assignment {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public int subjectId;
    public String title;
    public String description;
    public long dueDate;
    public boolean completed;
    public boolean reminderSent;
    public long createdAt;
    
    @Ignore
    public Assignment(int subjectId, String title, String description, long dueDate) {
        this.subjectId = subjectId;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.completed = false;
        this.reminderSent = false;
        this.createdAt = System.currentTimeMillis();
    }
    
    public Assignment() {
    }
    
    public long getDaysUntilDue() {
        long now = System.currentTimeMillis();
        return (dueDate - now) / (1000 * 60 * 60 * 24);
    }
    
    public String getDetailedCountdown() {
        long now = System.currentTimeMillis();
        long diff = dueDate - now;
        
        if (diff <= 0) {
            return "Overdue!";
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
    
    public boolean isOverdue() {
        return !completed && System.currentTimeMillis() > dueDate;
    }
}
