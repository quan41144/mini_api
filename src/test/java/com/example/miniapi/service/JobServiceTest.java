package com.example.miniapi.service;

import com.example.miniapi.common.JobStatus;
import com.example.miniapi.dto.JobRequest;
import com.example.miniapi.dto.JobResponse;
import com.example.miniapi.entity.Company;
import com.example.miniapi.entity.Job;
import com.example.miniapi.exception.BadRequestException;
import com.example.miniapi.exception.ResourceNotFoundException;
import com.example.miniapi.repository.CompanyRepository;
import com.example.miniapi.repository.JobRepository;
import com.example.miniapi.service.impl.JobServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class JobServiceTest {
    @Mock private JobRepository jobRepository;
    @Mock private CompanyRepository companyRepository;
    @InjectMocks private JobServiceImpl jobService;

    @Test
    void create_shouldSucceed_whenValidRequest() {
        Company company = Company.builder().id(1L).name("FPT").build();
        JobRequest req = new JobRequest("Java Dev", "Spring Boot", new BigDecimal("1000"), new BigDecimal("2000"), "Ha Noi", JobStatus.OPEN, 1L);

        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));
        when(jobRepository.save(any(Job.class))).thenAnswer(inv -> {
            Job j = inv.getArgument(0);
            j.setId(5L);
            return j;
        });

        JobResponse res = jobService.create(req);

        assertThat(res.id()).isEqualTo(5L);
        assertThat(res.companyName()).isEqualTo("FPT");
    }

    @Test
    void create_shouldThrowBadRequest_whenSalaryMinGreaterThanMax() {
        JobRequest req = new JobRequest("Java Dev", "Desc", new BigDecimal("3000"), new BigDecimal("2000"), "Ha Noi", JobStatus.OPEN, 1L);

        assertThatThrownBy(() -> jobService.create(req))
                .isInstanceOf(BadRequestException.class);
        verifyNoInteractions(companyRepository, jobRepository);
    }

    @Test
    void create_shouldThrowNotFound_whenCompanyMissing() {
        JobRequest req = new JobRequest("Java Dev", "Desc", new BigDecimal("1000"), new BigDecimal("2000"), "Ha Noi", JobStatus.OPEN, 99L);
        when(companyRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> jobService.create(req))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
