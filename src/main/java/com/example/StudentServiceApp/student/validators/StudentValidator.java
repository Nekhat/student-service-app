package com.example.StudentServiceApp.student.validators;

import com.example.StudentServiceApp.exceptions.ErrorMessages;
import com.example.StudentServiceApp.exceptions.StudentNotValidException;
import com.example.StudentServiceApp.student.model.Student;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.Period;

public class StudentValidator {
    public StudentValidator() {
    }

    public static void execute(Student student)
    {
        if(!StringUtils.hasText(student.getName()))
        {
            throw new StudentNotValidException(ErrorMessages.NAME_REQUIRED.getMessage());
        }
        if(!StringUtils.hasText(student.getEmail()))
        {
            throw new StudentNotValidException(ErrorMessages.EMAIL_REQUIRED.getMessage());
        }
        if(student.getDob()==null)
        {
            throw new StudentNotValidException(ErrorMessages.DATE_OF_BIRTH_REQUIRED.getMessage());
        }
        if(student.getDob().isAfter(LocalDate.now()))
        {
            throw new StudentNotValidException(ErrorMessages.DATE_OF_BIRTH_NOT_FUTURE.getMessage());
        }
        if (student.getAge() == null) {
            throw new StudentNotValidException(ErrorMessages.AGE_REQUIRED.getMessage());
        }
        LocalDate dob = student.getDob();
        LocalDate today = LocalDate.now();
        int calculateAge = Period.between(dob,today).getYears();

        if(calculateAge!= student.getAge())
        {
            throw new StudentNotValidException(ErrorMessages.AGE_MISMATCH_DATE_OF_BIRTH.getMessage());
        }
    }
}
