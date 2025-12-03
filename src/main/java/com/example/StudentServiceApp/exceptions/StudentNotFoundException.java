package com.example.StudentServiceApp.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException() {

        // enum for this message
        super(ErrorMessages.STUDENT_NOT_FOUND.getMessage());
    }
}
