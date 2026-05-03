
package com.airtribe.learntrack.entity;

public class Enrollment {

    private int id;
    private int studentId;
    private int courseId;
    private String status;

    // CONSTRUCTOR
    public Enrollment(int id, int studentId, int courseId) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = "ACTIVE"; // default
    }

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getStatus() {
        return status;
    }

    public String complete() {

        if (status.equalsIgnoreCase("CANCELLED"))
            return "Enrollment can't be completed as it is cancelled";
        if (status.equalsIgnoreCase("COMPLETED"))
            return "Enrollment is already completed";

        status = "COMPLETED";
        return "COMPLETED";
    }

    public String cancel() {

        if (status.equalsIgnoreCase("COMPLETED"))
            return "Enrollment cannot be cancelled as course is already completed";

        if (status.equalsIgnoreCase("CANCELLED"))
            return "Enrollment already cancelled";

        status = "CANCELLED";
        return "CANCELLED";
    }

    @Override
    public String toString() {
        return "Enrollment " + id +
                " | Student:" + studentId +
                " | Course:" + courseId +
                " | Status:" + status;
    }
}