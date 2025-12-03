package com.example.StudentServiceApp.student.services;

import com.example.StudentServiceApp.student.Query;
import com.example.StudentServiceApp.student.StudentRepository;
import com.example.StudentServiceApp.student.model.Student;
import com.example.StudentServiceApp.student.model.StudentDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetStudentsService implements Query<Void, List<StudentDTO>>{

    public final StudentRepository studentRepository;

    public GetStudentsService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    @Override
    public ResponseEntity<List<StudentDTO>> execute(Void input) {

        List<Student> students = studentRepository.findAll();
        List<StudentDTO> studentDTOs = students.stream().map(StudentDTO:: new).toList();
        // Don't throw exception -> If none found, return empty list
        return ResponseEntity.status(HttpStatus.OK).body(studentDTOs);
    }
}
