package com.example.StudentServiceApp.student.services;

import com.example.StudentServiceApp.exceptions.StudentNotFoundException;
import com.example.StudentServiceApp.student.Query;
import com.example.StudentServiceApp.student.StudentRepository;
import com.example.StudentServiceApp.student.model.Student;
import com.example.StudentServiceApp.student.model.StudentDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetStudentService implements Query<Integer, StudentDTO> {

    private final StudentRepository studentRepository;

    public GetStudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    @Override
    public ResponseEntity<StudentDTO> execute(Integer input)
    {
        //account for null value if db can't find it
        Optional<Student> studentOptional = studentRepository.findById(input);
        if(studentOptional.isPresent())
        {
            return ResponseEntity.ok(new StudentDTO(studentOptional.get()));
        }
        //throw Student Not Found Exception
        throw new StudentNotFoundException();
    }
}
