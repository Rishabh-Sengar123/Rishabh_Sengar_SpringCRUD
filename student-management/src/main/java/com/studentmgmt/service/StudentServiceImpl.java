package com.studentmgmt.service;

import com.studentmgmt.exception.StudentNotFoundException;
import com.studentmgmt.model.Student;
import com.studentmgmt.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ┌──────────────────────────────────────────────────────────────┐
 * │  StudentServiceImpl  –  Business Logic Layer                 │
 * └──────────────────────────────────────────────────────────────┘
 *
 * @Service  → marks this class as a Spring-managed service bean.
 *
 * This layer:
 *  1. Delegates persistence work to StudentRepository.
 *  2. Applies business rules (e.g. "throw an error if not found").
 *  3. Keeps controllers thin – controllers only deal with HTTP.
 */
@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);

    // Constructor injection: Spring automatically passes the Repository bean here.
    // This is preferred over @Autowired on a field – it makes dependencies explicit
    // and makes the class easier to unit-test.
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ── CREATE ────────────────────────────────────────────────────────────────

    @Override
    public Student createStudent(Student student) {
        log.info("Creating student: {}", student.getEmail());
        return studentRepository.save(student);
    }

    // ── READ ALL ──────────────────────────────────────────────────────────────

    @Override
    public List<Student> getAllStudents() {
        log.info("Fetching all students");
        return studentRepository.findAll();
    }

    // ── READ ONE ──────────────────────────────────────────────────────────────

    /**
     * Retrieve a student or throw a domain-specific exception.
     * The GlobalExceptionHandler will catch StudentNotFoundException and
     * return a 404 response automatically – no try-catch needed here.
     */
    @Override
    public Student getStudentById(int id) {
        log.info("Fetching student id={}", id);
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    @Override
    public Student updateStudent(int id, Student student) {
        log.info("Updating student id={}", id);

        // Guard: confirm the student exists before updating
        // (throws StudentNotFoundException if not found)
        getStudentById(id);

        boolean updated = studentRepository.update(id, student);
        if (!updated) {
            throw new StudentNotFoundException(id);
        }

        // Return the updated student with the correct ID set
        student.setId(id);
        return student;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @Override
    public void deleteStudent(int id) {
        log.info("Deleting student id={}", id);

        // Guard: confirm the student exists before deleting
        getStudentById(id);

        studentRepository.deleteById(id);
    }
}
