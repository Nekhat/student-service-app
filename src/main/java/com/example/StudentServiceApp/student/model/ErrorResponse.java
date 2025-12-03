package com.example.StudentServiceApp.student.model;

public class ErrorResponse {

    //can make error message as big as needed with more properties
    private String message;

    public ErrorResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
