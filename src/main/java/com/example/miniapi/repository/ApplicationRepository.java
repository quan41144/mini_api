package com.example.miniapi.repository;

import com.example.miniapi.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByJobIdAndEmailIgnoreCase(Long jobId, String email);
}
