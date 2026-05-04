package com.airtribe.learntrack.entity;

public class Course {

    private int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;
    //Parameterized Constructor
    public Course(int id, String courseName,
                  String description,
                  int durationInWeeks) {

        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }

    public int getId() { return id; }
    public String getCourseName() { return courseName; }

    public void activate() { active = true; }

    public void deactivate() { active = false; }

    public boolean isActive() { return active; }

    @Override
    public String toString() {
        return id + " | " + courseName +
                " | Duration: " + durationInWeeks +
                " weeks | Active: " + active;
    }
}