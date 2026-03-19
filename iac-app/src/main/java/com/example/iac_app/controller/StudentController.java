package com.example.iac_app.controller;

import com.example.iac_app.model.Student;
import com.example.iac_app.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/register")
    public Student register(@RequestBody Student student) {
        return repo.save(student);
    }
}