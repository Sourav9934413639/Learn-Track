# Design Notes - Learn Track Project

## 1. Why ArrayList Instead of Array?

ArrayList was used instead of arrays because:

* Arrays have fixed size once created.
* The number of students, courses, and enrollments is dynamic.
* ArrayList automatically resizes when new elements are added.
* Provides useful built-in methods like add(), remove(), stream(), and forEach().

Therefore, ArrayList provides flexibility and cleaner code compared to traditional arrays.

---

## 2. Use of Static Members

Static members were used in the `IdGenerator` utility class.

Example:

* getNextStudentId()
* getNextCourseId()
* getNextEnrollmentId()

Reason for using static:

* ID counters must be shared across the entire application.
* IDs should increment globally regardless of object instances.
* No object creation is required to generate IDs.

Static variables ensure unique identifiers across the system.

---

## 3. Use of Inheritance

Inheritance was implemented using:

```
Person (Super Class)
        ↓
Student (Sub Class)
```

Common attributes such as:

* id
* firstName
* lastName
* email

were moved to the Person class.

### Benefits Gained

* Reduced code duplication
* Better code reusability
* Clear hierarchical design
* Demonstration of polymorphism using method overriding (`getName()`)

This design also allows easy future extension such as adding a Trainer class.
