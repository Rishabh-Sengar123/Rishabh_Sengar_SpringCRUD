package com.studentmgmt.service;

import com.studentmgmt.model.Student;
import java.util.List;

/**
 * ┌──────────────────────────────────────────────────────────┐
 * │  StudentService  –  Service Layer Interface              │
 * └──────────────────────────────────────────────────────────┘
 *
 * The Service layer sits BETWEEN the Controller and the Repository.
 *
 * Responsibilities:
 *  • Contains business logic (e.g. "can't enrol in a full course")
 *  • Coordinates between repositories if needed
 *  • Throws meaningful exceptions so the controller can respond correctly
 *
 * Keeping an interface here makes the service easy to mock in unit tests
 * and easy to swap for a different implementation later.
 */
public interface StudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(int id);     // throws StudentNotFoundException if missing

    Student updateStudent(int id, Student student);

    void deleteStudent(int id);         // throws StudentNotFoundException if missing
}
