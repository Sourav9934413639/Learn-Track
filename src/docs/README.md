# Learn Track - Java Console Application

## 📌 Project Description

**Learn Track** is a menu-driven Java console application designed to manage:

* Students
* Courses
* Enrollments

The project demonstrates core Java concepts including:

* Java Basics (variables, control flow)
* Object-Oriented Programming (OOP)
* Encapsulation
* Inheritance & Polymorphism
* Collections Framework (ArrayList)
* Exception Handling
* Static Members
* Clean Package Structure
* Modular Service-Based Design

All data is stored **in-memory** using collections.

---

## 📁 Project Structure

```
com.airtribe.learntrack
│
├── entity        → Student, Course, Enrollment, Person
├── service       → Business logic classes
├── ui            → Console Menu (Main.java)
├── util          → Helper utilities (IdGenerator, Validator)
├── exception     → Custom exceptions
└── docs          → Documentation files
```

---

## ⚙️ Technologies Used

* Java (JDK 18)
* IntelliJ IDEA Community Edition
* Java Collections Framework

---
## Class Diagram

```mermaid
classDiagram

%% ================= BASE CLASS =================
class Person {
    -int id
    -String firstName
    -String lastName
    -String email
    +getId()
    +getEmail()
    +getName()
}

%% ================= ENTITIES =================
class Student {
    -String batch
    -boolean active
    +activate()
    +deactivate()
}

class Course {
    -int id
    -String courseName
    -String description
    -String durationInWeeks
    -boolean active
}

class Enrollment {
    -int id
    -int studentId
    -int courseId
    -String status
}

%% ================= SERVICES =================
class StudentService {
    +addStudent()
    +listStudents()
    +getStudentById()
    +deactivateStudent()
    +activateStudent()
}

class CourseService {
    +addCourse()
    +listCourses()
    +getCourseById()
    +activateCourse()
    +deactivateCourse()
}

class EnrollmentService {
    +enrollStudent()
    +viewEnrollmentsForStudent()
    +getEnrollment()
    +markCompleted()
    +cancelEnrollment()
}

%% ================= UTILITIES =================
class IdGenerator {
    <<static>>
    +getNextStudentId()
    +getNextCourseId()
    +getNextEnrollmentId()
}

class EntityNotFoundException

%% ================= UI =================
class Main {
    +main()
    +showMenu()
    +safeRun()
}

%% ================= RELATIONSHIPS =================

Person <|-- Student

Student <-- Enrollment
Course <-- Enrollment

StudentService --> Student
CourseService --> Course
EnrollmentService --> Enrollment

EnrollmentService --> StudentService
EnrollmentService --> CourseService

StudentService ..> EntityNotFoundException
CourseService ..> EntityNotFoundException
EnrollmentService ..> EntityNotFoundException

StudentService --> IdGenerator
CourseService --> IdGenerator
EnrollmentService --> IdGenerator

Main --> StudentService
Main --> CourseService
Main --> EnrollmentService
```
---

## ▶️ How to Compile and Run

### Step 1 — Compile Project

Using IntelliJ IDEA:

1. Open project **Learn Track**
2. Navigate to:

```
ui/Main.java
```

3. Right-click → **Run Main**

---

### Step 2 — Run Using Terminal (Optional)

Compile:

```
javac com/airtribe/learntrack/ui/Main.java
```

Run:

```
java com.airtribe.learntrack.ui.Main
```

---

## 🖥 Application Features

### Student Management

* Add Student
* View Students
* Search Student
* Activate/Deactivate Student
* Update Student

### Course Management

* Add Course
* View Courses
* Activate/Deactivate Course

### Enrollment Management

* Enroll Student in Course
* Prevent Duplicate Enrollment
* View Student Enrollments
* Complete Enrollment
* Cancel Enrollment

---

## 🧠 Concepts Demonstrated

* Encapsulation using private fields
* Constructor overloading
* Inheritance using Person → Student hierarchy
* Method overriding & polymorphism
* Static ID generation
* Custom exception handling
* Layered architecture (UI → Service → Entity)

---

## 👨‍💻 Author

Java Learning Project — Learn Track-by Sourav Kumar Sinha
