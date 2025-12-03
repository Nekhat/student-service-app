package com.example.StudentServiceApp.student.services;

import com.example.StudentServiceApp.exceptions.StudentNotFoundException;
import com.example.StudentServiceApp.student.Command;
import com.example.StudentServiceApp.student.StudentRepository;
import com.example.StudentServiceApp.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeleteStudentService  implements Command<Integer, Void> {

    private final StudentRepository studentRepository;

    public DeleteStudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    @Override
    public ResponseEntity<Void> execute(Integer id)
    {
        Optional<Student> studentOptional = studentRepository.findById(id);
        if(studentOptional.isPresent())
        {
            studentRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        //throw Student Not Found Exception
        throw new StudentNotFoundException();
    }
}
