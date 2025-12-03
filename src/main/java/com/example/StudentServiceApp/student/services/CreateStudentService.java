package com.example.StudentServiceApp.student.services;

import com.example.StudentServiceApp.exceptions.ErrorMessages;
import com.example.StudentServiceApp.exceptions.StudentNotValidException;
import com.example.StudentServiceApp.student.Command;
import com.example.StudentServiceApp.student.StudentRepository;
import com.example.StudentServiceApp.student.model.Student;
import com.example.StudentServiceApp.student.model.StudentDTO;
import com.example.StudentServiceApp.student.validators.StudentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.Period;

@Service
public class CreateStudentService implements Command<Student, StudentDTO> {

    private final StudentRepository studentRepository;

    public CreateStudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public ResponseEntity<StudentDTO> execute(Student student) {
        StudentValidator.execute(student);
        Student savedStudent = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(new StudentDTO(savedStudent));
    }
}













