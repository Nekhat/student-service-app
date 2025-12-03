package com.example.StudentServiceApp.student;

import com.example.StudentServiceApp.exceptions.StudentNotFoundException;
import com.example.StudentServiceApp.student.model.ErrorResponse;
import com.example.StudentServiceApp.student.model.Student;
import com.example.StudentServiceApp.student.model.StudentDTO;
import com.example.StudentServiceApp.student.model.UpdateStudentCommand;
import com.example.StudentServiceApp.student.services.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController
    {
        private final CreateStudentService createStudentService;
        private final GetStudentsService getStudentsService;
        private final UpdateStudentService updateStudentService;
        private  final DeleteStudentService deleteStudentService;
        private final GetStudentService getStudentService;

        public StudentController(CreateStudentService createStudentService,
                                 UpdateStudentService updateStudentService,
                                 GetStudentsService getStudentsService,
                                 DeleteStudentService deleteStudentService,
                                 GetStudentService getStudentService) {
            this.createStudentService = createStudentService;
            this.updateStudentService = updateStudentService;
            this.getStudentsService = getStudentsService;
            this.deleteStudentService = deleteStudentService;
            this.getStudentService=getStudentService;
        }

        @PostMapping("/student")
        public ResponseEntity<StudentDTO> createStudent(@RequestBody Student student)
        {
            return createStudentService.execute(student);
        }

        @GetMapping("/students")
        public ResponseEntity<List<StudentDTO>>getStudents()
        {
            return getStudentsService.execute(null);
        }

        // New get mapping for find by id
        @GetMapping("/student/{id}")
        public  ResponseEntity<StudentDTO> getStudentById(@PathVariable Integer id)
        {
            return getStudentService.execute(id);
        }


        @PutMapping("/student/{id}")
        public ResponseEntity<StudentDTO> updateStudent(@PathVariable Integer id,
                                                        @RequestBody Student student)
        {
            // Need to pass in both id and student together
            return updateStudentService.execute(new UpdateStudentCommand(id, student));
        }

        @DeleteMapping("/student/{id}")
        public ResponseEntity<Void> deleteStudent(@PathVariable Integer id)
        {
            return deleteStudentService.execute(id);
        }

    }

