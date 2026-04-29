package com.studentmgmt.repository;

import com.studentmgmt.model.Student;
import java.util.List;
import java.util.Optional;

/**
 * ┌──────────────────────────────────────────────────────────┐
 * │  StudentRepository  –  Repository Interface              │
 * └──────────────────────────────────────────────────────────┘
 *
 * Defines the CONTRACT for all database operations on Student.
 *
 * Why an interface?
 *  → Decouples the service layer from the concrete database
 *    implementation.  If you later switch from H2 to PostgreSQL
 *    or even to MongoDB, only the Impl class changes – not the
 *    service or controller.
 *
 * This follows the Repository Pattern (part of Domain-Driven Design).
 */
public interface StudentRepository {

    /** Insert a new student and return the auto-generated ID. */
    Student save(Student student);

    /** Retrieve every student in the table. */
    List<Student> findAll();

    /**
     * Find a single student by primary key.
     * Returns Optional.empty() if no record is found (avoids null checks).
     */
    Optional<Student> findById(int id);

    /** Update an existing student's details. Returns true if a row was changed. */
    boolean update(int id, Student student);

    /** Delete a student by ID. Returns true if a row was deleted. */
    boolean deleteById(int id);
}
