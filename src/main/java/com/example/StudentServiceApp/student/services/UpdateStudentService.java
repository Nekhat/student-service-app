package com.example.StudentServiceApp.student.services;

import com.example.StudentServiceApp.exceptions.StudentNotFoundException;
import com.example.StudentServiceApp.student.Command;
import com.example.StudentServiceApp.student.StudentRepository;
import com.example.StudentServiceApp.student.model.Student;
import com.example.StudentServiceApp.student.model.StudentDTO;
import com.example.StudentServiceApp.student.model.UpdateStudentCommand;
import com.example.StudentServiceApp.student.validators.StudentValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UpdateStudentService implements Command<UpdateStudentCommand, StudentDTO> {

    private final StudentRepository studentRepository;

    public UpdateStudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    @Override
    public ResponseEntity<StudentDTO> execute(UpdateStudentCommand command)
    {
        Optional<Student> studentOptional = studentRepository.findById(command.getId());
        if(studentOptional.isPresent())
        {
            Student student = studentOptional.get();
            student.setName(command.getStudent().getName());
            student.setEmail(command.getStudent().getEmail());
            student.setAge(command.getStudent().getAge());
            student.setDob(command.getStudent().getDob());
            StudentValidator.execute(student);
            studentRepository.save(student);
            return ResponseEntity.ok(new StudentDTO(student));
        }

        // Throw Student Not Found Exception
        throw new StudentNotFoundException();
    }
}

