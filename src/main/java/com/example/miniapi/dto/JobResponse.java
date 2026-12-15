package com.example.miniapi.dto;

import com.example.miniapi.common.JobStatus;
import com.example.miniapi.entity.Job;

import java.time.LocalDateTime;

public record JobResponse(
        Long id,
        String title,
        String description,
        Double salaryMin,
        Double salaryMax,
        String location,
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
