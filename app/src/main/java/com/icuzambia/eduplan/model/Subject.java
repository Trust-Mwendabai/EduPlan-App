package com.icuzambia.eduplan.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "subjects")
public class Subject {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String name;
    public String color;
    public long createdAt;
    
    @Ignore
    public Subject(String name, String color) {
        this.name = name;
        this.color = color;
        this.createdAt = System.currentTimeMillis();
    }
    
    public Subject() {
    }
}
