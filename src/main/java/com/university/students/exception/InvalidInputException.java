package com.university.students.exception;

public class InvalidInputException extends RuntimeException {

    private final String field;

    public InvalidInputException(String field, String message) {
        super("Invalid input for field '" + field + "': " + message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
