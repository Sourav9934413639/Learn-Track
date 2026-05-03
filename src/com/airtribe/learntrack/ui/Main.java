
package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService =
                new EnrollmentService(studentService, courseService);

        boolean running = true;

        while (running) {

            showMenu();

            System.out.print("Enter choice: ");

            try {

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1 -> safeRun(() ->
                            addStudent(scanner, studentService));

                    case 2 -> safeRun(studentService::listStudents);

                    case 3 -> safeRun(() ->
                            searchStudent(scanner, studentService));

                    case 4 -> safeRun(() ->
                            deactivateStudent(scanner, studentService));

                    case 5 -> safeRun(() ->
                            activateStudent(scanner, studentService));

                    case 6 -> safeRun(() ->
                            addCourse(scanner, courseService));

                    case 7 -> safeRun(courseService::listCourses);

                    case 8 -> safeRun(() ->
                            activateCourse(scanner, courseService));

                    case 9 -> safeRun(() ->
                            deactivateCourse(scanner, courseService));

                    case 10 -> safeRun(() ->
                            enrollStudent(scanner, enrollmentService));

                    case 11 -> safeRun(() ->
                            viewEnrollments(scanner, enrollmentService));

                    case 12 -> safeRun(() ->
                            markCompleted(scanner, enrollmentService));

                    case 13 -> safeRun(() ->
                            cancelEnrollment(scanner, enrollmentService));
                    case 0 -> {
                        running = false;
                        System.out.println("Exiting LearnTrack...");
                    }

                    default -> System.out.println("Invalid option!");

                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        scanner.close();
    }
    private static void safeRun(Operation op) {

        try {
            op.execute();
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error occurred.");
        }
    }

    @FunctionalInterface
    interface Operation {
        void execute() throws Exception;
    }
    private static void showMenu() {

        System.out.println("""
                
                ===== LEARN TRACK MENU =====
                --- Student Management ---
                1. Add Student
                2. View Students
                3. Search Student by ID
                4. Deactivate Student
                5. Activate Student
                
                --- Course Management ---
                6. Add Course
                7. View Courses
                8. Activate Course
                9. Deactivate Course
                
                --- Enrollment Management ---
                10. Enroll Student in Course
                11. View Enrollments for Student
                12. Mark Enrollment Completed
                13. Cancel Enrollment
                
                0. Exit
                """);
    }



    private static void addStudent(Scanner sc,
                                   StudentService service) {

        System.out.print("First Name: ");
        String fn = sc.nextLine();

        System.out.print("Last Name: ");
        String ln = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Batch: ");
        String batch = sc.nextLine();

        service.addStudent(fn, ln, email, batch);
        System.out.println("Student added successfully!");
    }

    private static void searchStudent(Scanner sc,
                                      StudentService service)
            throws EntityNotFoundException {

        System.out.print("Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.println(service.getStudentById(id));
    }

    private static void deactivateStudent(Scanner sc,
                                          StudentService service)
            throws EntityNotFoundException {

        System.out.print("Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        service.deactivateStudent(id);
        //System.out.println("Student deactivated.");
    }

    private static void activateStudent(Scanner sc,
                                          StudentService service)
            throws EntityNotFoundException {

        System.out.print("Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        service.activateStudent(id);
        //System.out.println("Student deactivated.");
    }

    // ================= COURSE =================

    private static void addCourse(Scanner sc,
                                  CourseService service) {

        System.out.print("Course Name: ");
        String name = sc.nextLine();

        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.print("Duration (weeks): ");
        int duration = Integer.parseInt(sc.nextLine());

        service.addCourse(name, desc, duration);
        System.out.println("Course added successfully!");
    }

    private static void activateCourse(Scanner sc,
                                       CourseService service)
            throws EntityNotFoundException {

        System.out.print("Course ID: ");
        int id = Integer.parseInt(sc.nextLine());

        service.activateCourse(id);
    }

    private static void deactivateCourse(Scanner sc,
                                         CourseService service)
            throws EntityNotFoundException {

        System.out.print("Course ID: ");
        int id = Integer.parseInt(sc.nextLine());

        service.deactivateCourse(id);
    }

    // ================= ENROLLMENT =================

    private static void enrollStudent(Scanner sc,
                                      EnrollmentService service)
            throws EntityNotFoundException {

        System.out.print("Student ID: ");
        int sid = Integer.parseInt(sc.nextLine());

        System.out.print("Course ID: ");
        int cid = Integer.parseInt(sc.nextLine());

        System.out.println(service.enrollStudent(sid, cid));
    }

    private static void viewEnrollments(Scanner sc,
                                        EnrollmentService service)
            throws EntityNotFoundException {

        System.out.print("Student ID: ");
        int sid = Integer.parseInt(sc.nextLine());

        service.viewEnrollmentsForStudent(sid);
    }

    private static void markCompleted(Scanner sc,
                                      EnrollmentService service)
            throws EntityNotFoundException {

        System.out.print("Enrollment ID: ");
        int eid = Integer.parseInt(sc.nextLine());

        System.out.println(service.markCompleted(eid));
    }

    private static void cancelEnrollment(Scanner sc,
                                         EnrollmentService service)
            throws EntityNotFoundException {

        System.out.print("Enrollment ID: ");
        int eid = Integer.parseInt(sc.nextLine());

        System.out.println(service.cancelEnrollment(eid));
    }
}