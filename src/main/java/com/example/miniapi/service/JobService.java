package com.example.miniapi.service;

import com.example.miniapi.common.JobStatus;
import com.example.miniapi.dto.JobRequest;
import com.example.miniapi.dto.JobResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobService {
    JobResponse create(JobRequest req);
    Page<JobResponse> search(String keyword, String location, JobStatus status, Pageable pageable);
    JobResponse getById(Long id);
    JobResponse update(Long id, JobRequest req);
    void delete(Long id);
}
