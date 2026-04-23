package com.re.edupath.model;

import java.time.LocalDate;

public class Course {
    private String id;
    private String name;
    private String description;
    private String level;
    private Double fee;
    private LocalDate startDate;
    private String duration;
    private String teacher;
    private int studentCount;
    private int maxStudents;

    public Course() {
    }

    public Course(String id, String name, String description, String level, Double fee, LocalDate startDate, String duration, String teacher, int studentCount, int maxStudents) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.level = level;
        this.fee = fee;
        this.startDate = startDate;
        this.duration = duration;
        this.teacher = teacher;
        this.studentCount = studentCount;
        this.maxStudents = maxStudents;
    }

    public boolean isFull() {
        return this.studentCount >= this.maxStudents;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public Double getFee() {
        return fee;
    }

    public void setFee(Double fee) {
        this.fee = fee;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(int maxStudents) {
        this.maxStudents = maxStudents;
    }
}
