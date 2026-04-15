package com.attendance.system.dto;

import com.attendance.system.model.Student;

public class AttendanceSummary {

    private final Student student;
    private final long totalMarked;
    private final long presentCount;
    private final double percentage;

    public AttendanceSummary(Student student, long totalMarked, long presentCount, double percentage) {
        this.student = student;
        this.totalMarked = totalMarked;
        this.presentCount = presentCount;
        this.percentage = percentage;
    }

    public Student getStudent() {
        return student;
    }

    public long getTotalMarked() {
        return totalMarked;
    }

    public long getPresentCount() {
        return presentCount;
    }

    public double getPercentage() {
        return percentage;
    }
}