package com.example.StudentServiceApp.exceptions;

public enum ErrorMessages {
    STUDENT_NOT_FOUND("Student Not Found"),
    NAME_REQUIRED("Name is required"),
    EMAIL_REQUIRED("Email is required"),
    DATE_OF_BIRTH_REQUIRED("Date of birth is required"),
    DATE_OF_BIRTH_NOT_FUTURE("Date of Birth cannot be in the future"),
    AGE_REQUIRED("Age is required"),
    AGE_MISMATCH_DATE_OF_BIRTH("Age does not match Date of Birth");
    //can add to this list over time
    //messages all in one place

    private final String message;

    //constructor
    ErrorMessages(String message) {
        this.message = message;
    }

    //getter
    public String getMessage() {
        return message;
    }
}
