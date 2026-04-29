package com.studentmgmt.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * ┌──────────────────────────────────────────────────────┐
 * │  Student  –  Domain Model / Entity                   │
 * └──────────────────────────────────────────────────────┘
 *
 * This POJO (Plain Old Java Object) represents a row in the
 * "students" table.  There is NO JPA/Hibernate annotation here –
 * we map rows to this object manually in the Repository layer.
 *
 * Validation annotations (@NotBlank, @Email, etc.) are from
 * jakarta.validation and are enforced by Spring when a controller
 * method parameter is annotated with @Valid.
 */
public class Student {

    // ── Fields ────────────────────────────────────────────────

    private Integer id;          // Primary key; null when creating a new student

    @NotBlank(message = "Name must not be blank")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email must be a valid email address")
    private String email;

    @NotBlank(message = "Course must not be blank")
    @Size(max = 100, message = "Course cannot exceed 100 characters")
    private String course;

    // ── Constructors ──────────────────────────────────────────

    /** No-arg constructor required by JdbcTemplate's BeanPropertyRowMapper */
    public Student() {}

    /** Full constructor – useful when building objects from query results */
    public Student(Integer id, String name, String email, String course) {
        this.id     = id;
        this.name   = name;
        this.email  = email;
        this.course = course;
    }

    // ── Getters & Setters ─────────────────────────────────────

    public Integer getId()              { return id; }
    public void    setId(Integer id)    { this.id = id; }

    public String  getName()            { return name; }
    public void    setName(String name) { this.name = name; }

    public String  getEmail()             { return email; }
    public void    setEmail(String email) { this.email = email; }

    public String  getCourse()              { return course; }
    public void    setCourse(String course) { this.course = course; }

    // ── toString – handy for logging ──────────────────────────

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', email='" + email
                + "', course='" + course + "'}";
    }
}
