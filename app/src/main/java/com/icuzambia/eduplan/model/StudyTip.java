package com.icuzambia.eduplan.model;

public class StudyTip {
    private String title;
    private String description;
    private String iconType;
    private String color;

    public StudyTip(String title, String description, String iconType, String color) {
        this.title = title;
        this.description = description;
        this.iconType = iconType;
        this.color = color;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getIconType() { return iconType; }
    public String getColor() { return color; }
}
