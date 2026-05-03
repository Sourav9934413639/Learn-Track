
package com.airtribe.learntrack.entity;

public class Student extends Person {

    private String batch;
    private boolean active;

    // Default constructor
    public Student() {}

    // Parameterized constructor
    public Student(int id,
                   String firstName,
                   String lastName,
                   String email,
                   String batch) {

        super(id, firstName, lastName, email);

        this.batch = batch;
        this.active = true;
    }

    // Constructor Overloading
    public Student(int id,
                   String firstName,
                   String lastName,
                   String batch) {

        super(id, firstName, lastName, "NA");

        this.batch = batch;
        this.active = true;
    }

    @Override
    public String getName() {
        return "Student: " + super.getName();
    }

    public String deactivate() {
        active = false;
        return getName() + " is deactivated";
    }

    public String activate() {
        active = true;
        return getName() + " is activated";
    }

    public boolean isActive() {
        return active;
    }

    public String getBatch() {
        return batch;
    }

    @Override
    public String toString() {
        return id + " | "
                + getName()
                + " | Batch: " + batch
                + " | Active: " + active;
    }
}