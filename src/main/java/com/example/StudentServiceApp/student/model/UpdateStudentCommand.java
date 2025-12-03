package com.example.StudentServiceApp.student.model;


public class UpdateStudentCommand {
    private Integer id;
    private Student student;

    //Constructors
    public UpdateStudentCommand(Integer id, Student student) {
        this.id = id;
        this.student = student;
    }

    //Getters
    public Integer getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    //Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
