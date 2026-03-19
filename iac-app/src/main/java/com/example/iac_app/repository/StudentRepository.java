package com.example.iac_app.repository;


import com.example.iac_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByRefCode(String refCode);
}
