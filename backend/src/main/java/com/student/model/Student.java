package com.student.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Student is a MongoDB Document (like a table row in SQL).
 * Each field maps to a MongoDB field inside the "students" collection.
 */
@Document(collection = "students")
public class Student {

    @Id  // MongoDB's _id field
    private String id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    private String email;

    @NotBlank(message = "Course is required")
    private String course;

    // Default constructor (required by Spring)
    public Student() {}

    // Parameterized constructor
    public Student(String name, String email, String course) {
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // --- Getters ---
    public String getId()     { return id; }
    public String getName()   { return name; }
    public String getEmail()  { return email; }
    public String getCourse() { return course; }

    // --- Setters ---
    public void setId(String id)         { this.id = id; }
    public void setName(String name)     { this.name = name; }
    public void setEmail(String email)   { this.email = email; }
    public void setCourse(String course) { this.course = course; }
}
