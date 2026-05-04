
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> students = new ArrayList<>();
    public void addStudent(String firstName,
                           String lastName,
                           String email,
                           String batch) {

        int id = IdGenerator.getNextStudentId();

        Student student =
                new Student(id, firstName, lastName, email, batch);

        students.add(student);
    }

    public void addStudent(String firstName,
                           String lastName,
                           String batch) {

        int id = IdGenerator.getNextStudentId();

        students.add(
                new Student(id, firstName, lastName, batch)
        );
    }

    public void listStudents() {

        if(students.isEmpty()){
            System.out.println("No students available.");
            return;
        }

        students.forEach(System.out::println);
    }
    public Student getStudentById(int id)
            throws EntityNotFoundException {

        for(Student s : students){
            if(s.getId() == id)
                return s;
        }

        throw new EntityNotFoundException(
                "Student with ID " + id + " not found"
        );
    }

    public String deactivateStudent(int id)
            throws EntityNotFoundException {

        Student s = getStudentById(id);
        System.out.println(s.getName() + " is deactivated");
        return s.deactivate();
    }

    public String activateStudent(int id)
            throws EntityNotFoundException {

        Student s = getStudentById(id);
        System.out.println(s.getName() + " is activated");
        return s.activate();
    }
}