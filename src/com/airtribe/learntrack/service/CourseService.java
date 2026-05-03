package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    public void addCourse(String name,
                          String description,
                          int durationWeeks) {

        courses.add(
                new Course(
                        IdGenerator.getNextCourseId(),
                        name,
                        description,
                        durationWeeks
                )
        );
    }
    public void listCourses(){

        if(courses.isEmpty()){
            System.out.println("No courses available.");
            return;
        }

        courses.forEach(System.out::println);
    }

    public Course getCourseById(int id)
            throws EntityNotFoundException {

        for(Course c : courses){
            if(c.getId() == id)
                return c;
        }

        throw new EntityNotFoundException(
                "Course with ID " + id + " not found"
        );
    }

    public void activateCourse(int id)
            throws EntityNotFoundException {

        getCourseById(id).activate();
        System.out.println("Course "+getCourseById(id).getCourseName()+ " got activated.");
    }

    public void deactivateCourse(int id)
            throws EntityNotFoundException {

        getCourseById(id).deactivate();
        System.out.println("Course "+getCourseById(id).getCourseName()+ " got deactivated.");
    }

    public boolean courseExists(int id){
        return courses.stream()
                .anyMatch(c -> c.getId() == id);
    }
}