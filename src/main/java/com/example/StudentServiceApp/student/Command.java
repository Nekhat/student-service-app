package com.example.StudentServiceApp.student;

import org.springframework.http.ResponseEntity;

public interface Command<I,O>{
    public ResponseEntity<O> execute(I input);
}
