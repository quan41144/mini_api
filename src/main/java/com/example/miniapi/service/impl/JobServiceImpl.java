package com.example.miniapi.service.impl;

import com.example.miniapi.common.JobStatus;
import com.example.miniapi.dto.JobRequest;
import com.example.miniapi.dto.JobResponse;
import com.example.miniapi.entity.Company;
import com.example.miniapi.entity.Job;
import com.example.miniapi.exception.BadRequestException;
import com.example.miniapi.exception.ResourceNotFoundException;
import com.example.miniapi.repository.CompanyRepository;
import com.example.miniapi.repository.JobRepository;
import com.example.miniapi.repository.JobSpecification;
import com.example.miniapi.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;
    @Override
    @Transactional
    public JobResponse create(JobRequest req) {
        validateSalary(req);
        Company company = companyRepository.findById(req.companyId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công ty với id: " + req.companyId()));

        Job job = Job.builder()
                .title(req.title().trim())
                .description(req.description().trim())
                .salaryMin(req.salaryMin())
                .salaryMax(req.salaryMax())
                .address(req.address().trim())
                .status(req.status() != null ? req.status() : JobStatus.OPEN)
                .company(company)
                .build();
        return JobResponse.from(jobRepository.save(job));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<JobResponse> search(String keyword, String location, JobStatus status, Pageable pageable) {
        return jobRepository.findAll(JobSpecification.filter(keyword, location, status), pageable)
                .map(JobResponse::from);
    }

    @Override
    @Transactional(readOnly = true)
    public JobResponse getById(Long id) {
        return JobResponse.from(findEntity(id));
    }

    @Override
    @Transactional
    public JobResponse update(Long id, JobRequest req) {
        validateSalary(req);
        Job job = findEntity(id);
        Company company = companyRepository.findById(req.companyId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công ty với id: " + req.companyId()));

        job.setTitle(req.title().trim());
        job.setDescription(req.description().trim());
        job.setSalaryMin(req.salaryMin());
        job.setSalaryMax(req.salaryMax());
        job.setAddress(req.address().trim());
        if (req.status() != null) job.setStatus(req.status());
        job.setCompany(company);

        return JobResponse.from(jobRepository.save(job));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        jobRepository.delete(findEntity(id));
    }
    private Job findEntity(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công việc với id: " + id));
    }

    private void validateSalary(JobRequest req) {
        if (req.salaryMin().compareTo(req.salaryMax()) > 0) {
            throw new BadRequestException("Lương tối thiểu không được lớn hơn lương tối đa");
        }
    }
}
