
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;

import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private final List<Enrollment> enrollments = new ArrayList<>();

    private final StudentService studentService;
    private final CourseService courseService;

    // DEPENDENCY INJECTION
    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    // ==============================
    // ENROLL STUDENT
    // ==============================
//
//    public void enrollStudent(int studentId, int courseId)
//            throws EntityNotFoundException {
//
//        // Validate student & course
//        studentService.getStudentById(studentId);
//        courseService.getCourseById(courseId);
//
//        // ❗ Check if student already has ACTIVE enrollment
//        for (Enrollment e : enrollments) {
//
//            if (e.getStudentId() == studentId &&
//                    e.getStatus().equalsIgnoreCase("ACTIVE")) {
//
//                System.out.println(
//                        "Student already enrolled in another ACTIVE course!");
//                return;
//            }
//        }
//
//        // Create new enrollment
//        enrollments.add(
//                new Enrollment(
//                        IdGenerator.getNextEnrollmentId(),
//                        studentId,
//                        courseId
//                )
//        );
//
//        System.out.println("Enrollment successful!");
//    }
    public String enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException {

        var student = studentService.getStudentById(studentId);
        var course = courseService.getCourseById(courseId);

        String studentName =
                student.getName();

        String courseName = course.getCourseName();
        if (!student.isActive()) {
            return "The student: " + studentName + " is not available";
        }
        if (!course.isActive()) {
            return "The course: " + courseName + " is not available";
        }


        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId &&
                    e.getCourseId() == courseId &&
                    e.getStatus().equalsIgnoreCase("ACTIVE")) {

                return studentName +
                        " is already enrolled in " +
                        courseName + " course";
            }


            if (e.getStudentId() == studentId &&
                    e.getStatus().equalsIgnoreCase("ACTIVE")) {

                var activeCourse =
                        courseService.getCourseById(e.getCourseId());

                return studentName +
                        " is active in " +
                        activeCourse.getCourseName() +
                        " course";
            }
        }


        enrollments.add(
                new Enrollment(
                        IdGenerator.getNextEnrollmentId(),
                        studentId,
                        courseId
                )
        );

        return studentName +
                " is enrolled in " +
                courseName + " course";
    }
    public void viewEnrollmentsForStudent(int studentId)
            throws EntityNotFoundException {

        var student = studentService.getStudentById(studentId);

        boolean found = false;

        for (Enrollment e : enrollments) {

            if (e.getStudentId() == studentId) {

                var course =
                        courseService.getCourseById(e.getCourseId());

                System.out.println(
                        "Enrollment " + e.getId()
                                + " | Student: "
                                + student.getName()
                                + " | Course: "
                                + course.getCourseName()
                                + " | Status: "
                                + e.getStatus()
                );

                found = true;
            }
        }

        if (!found)
            System.out.println("No enrollments found.");
    }

    private Enrollment getEnrollment(int id)
            throws EntityNotFoundException {

        for (Enrollment e : enrollments) {
            if (e.getId() == id)
                return e;
        }

        throw new EntityNotFoundException("Enrollment not found");
    }
    public String markCompleted(int enrollmentId)
            throws EntityNotFoundException {

        Enrollment enrollment = getEnrollment(enrollmentId);

        String result = enrollment.complete();

        if(result.equals("COMPLETED")) {

            Student student =
                    studentService.getStudentById(enrollment.getStudentId());

            Course course =
                    courseService.getCourseById(enrollment.getCourseId());

            return "The enrollment for "
                    + student.getName()
                    + " in "
                    + course.getCourseName()
                    + " course is completed.";
        }

        return result;
    }

    public String cancelEnrollment(int enrollmentId)
            throws EntityNotFoundException {

        Enrollment enrollment = getEnrollment(enrollmentId);

        String result = enrollment.cancel();

        if(result.equals("CANCELLED")) {

            Student student =
                    studentService.getStudentById(enrollment.getStudentId());

            Course course =
                    courseService.getCourseById(enrollment.getCourseId());

            return "The enrollment for "
                    + student.getName()
                    + " in "
                    + course.getCourseName()
                    + " course is cancelled.";
        }

        return result;
    }
}