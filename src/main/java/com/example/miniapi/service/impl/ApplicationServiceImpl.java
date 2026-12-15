package com.example.miniapi.service.impl;

import com.example.miniapi.common.JobStatus;
import com.example.miniapi.dto.ApplicationRequest;
import com.example.miniapi.dto.ApplicationResponse;
import com.example.miniapi.entity.Application;
import com.example.miniapi.entity.Job;
import com.example.miniapi.exception.BadRequestException;
import com.example.miniapi.exception.ConflictException;
import com.example.miniapi.exception.ResourceNotFoundException;
import com.example.miniapi.repository.ApplicationRepository;
import com.example.miniapi.repository.JobRepository;
import com.example.miniapi.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    @Override
    @Transactional
    public ApplicationResponse apply(Long jobId, ApplicationRequest req) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công việc với id: " + jobId));

        if (job.getStatus() == JobStatus.CLOSED) {
            throw new BadRequestException("Công việc này đã đóng, không thể nộp hồ sơ");
        }

        String normalizedEmail = req.email().trim().toLowerCase();
        if (applicationRepository.existsByJobIdAndEmailIgnoreCase(jobId, normalizedEmail)) {
            throw new ConflictException("Email này đã ứng tuyển vào công việc này rồi");
        }

        Application app = Application.builder()
                .job(job)
                .fullName(req.fullName().trim())
                .email(normalizedEmail)
                .linkCV(req.linkCV().trim())
                .build();

        return ApplicationResponse.from(applicationRepository.save(app));
    }
}
