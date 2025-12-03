package com.example.StudentServiceApp.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class StudentNotValidException extends RuntimeException
{
    public StudentNotValidException(String message) {
        super(message);
    }
}