package com.example.iac_app.service;

import com.example.iac_app.model.Ambassador;
import com.example.iac_app.repository.AmbassadorRepository;
import com.example.iac_app.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@Service
public class AmbassadorService {

    private final AmbassadorRepository repo;

    @Autowired
    private StudentRepository studentRepo;

    public AmbassadorService(AmbassadorRepository repo) {
        this.repo = repo;
    }

    public Ambassador register(Ambassador ambassador) {
        ambassador.setRefCode("CA" + UUID.randomUUID().toString().substring(0,5));
        return repo.save(ambassador);
    }

    public int getCount(String refCode) {
        return studentRepo.findByRefCode(refCode).size();
    }
}