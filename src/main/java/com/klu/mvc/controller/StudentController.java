package com.klu.mvc.controller;

import com.klu.mvc.model.Student;
import com.klu.mvc.exception.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("Invalid ID! ID must be positive");
        }

        if (id != 1) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }

        return new Student(1, "Ravi");
    }
}