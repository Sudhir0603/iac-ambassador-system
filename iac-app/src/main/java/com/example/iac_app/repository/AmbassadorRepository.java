package com.example.iac_app.repository;


import com.example.iac_app.model.Ambassador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AmbassadorRepository extends JpaRepository<Ambassador, Long> {
    Optional<Ambassador> findByRefCode(String refCode);
}
