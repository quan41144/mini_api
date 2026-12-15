package com.example.miniapi.dto;

import com.example.miniapi.common.JobStatus;
import com.example.miniapi.entity.Job;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record JobResponse(
        Long id,
        String title,
        String description,
        BigDecimal salaryMin,
        BigDecimal salaryMax,
        String address,
        JobStatus status,
        Long companyId,
        String companyName,
        LocalDateTime createdAt
) {
    public static JobResponse from(Job j) {
        return new JobResponse(
                j.getId(), j.getTitle(), j.getDescription(),
                j.getSalaryMin(), j.getSalaryMax(), j.getAddress(),
                j.getStatus(), j.getCompany().getId(), j.getCompany().getName(),
                j.getCreatedAt()
        );
    }
}
