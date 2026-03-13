package com.university.students.exception;

public class StudentNotFoundException extends RuntimeException {

    private final long studentId;

    public StudentNotFoundException(long studentId) {
        super("Student not found with ID: " + studentId);
        this.studentId = studentId;
    }

    public long getStudentId() {
        return studentId;
    }
}
