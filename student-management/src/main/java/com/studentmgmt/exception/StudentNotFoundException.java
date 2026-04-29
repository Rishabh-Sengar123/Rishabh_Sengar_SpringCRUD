package com.studentmgmt.exception;


public class StudentNotFoundException extends RuntimeException {

    private final int studentId;

    public StudentNotFoundException(int studentId) {
        super("Student not found with id: " + studentId);
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }
}
