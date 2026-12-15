package com.example.miniapi.service;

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
import com.example.miniapi.service.impl.ApplicationServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ApplicationServiceTest {
    @Mock
    private ApplicationRepository applicationRepository;
    @Mock private JobRepository jobRepository;
    @InjectMocks
    private ApplicationServiceImpl applicationService;

    @Test
    void apply_shouldSucceed_whenJobOpenAndEmailNotDuplicate() {
        Job job = Job.builder().id(1L).status(JobStatus.OPEN).build();
        ApplicationRequest req = new ApplicationRequest("Nguyen Van A", "A@Example.com", "https://cv.com/a.pdf");

        when(jobRepository.findById(1L)).thenReturn(Optional.of(job));
        when(applicationRepository.existsByJobIdAndEmailIgnoreCase(1L, "a@example.com")).thenReturn(false);
        when(applicationRepository.save(any(Application.class))).thenAnswer(inv -> {
            Application saved = inv.getArgument(0);
            saved.setId(10L);
            saved.setApplicationDate(LocalDateTime.now());
            return saved;
        });

        ApplicationResponse res = applicationService.apply(1L, req);

        assertThat(res.id()).isEqualTo(10L);
        assertThat(res.email()).isEqualTo("a@example.com");
        verify(applicationRepository).save(any(Application.class));
    }

    @Test
    void apply_shouldThrowNotFound_whenJobDoesNotExist() {
        when(jobRepository.findById(99L)).thenReturn(Optional.empty());
        ApplicationRequest req = new ApplicationRequest("A", "a@test.com", "https://cv.com/a.pdf");

        assertThatThrownBy(() -> applicationService.apply(99L, req))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void apply_shouldThrowBadRequest_whenJobIsClosed() {
        Job closedJob = Job.builder().id(1L).status(JobStatus.CLOSED).build();
        when(jobRepository.findById(1L)).thenReturn(Optional.of(closedJob));
        ApplicationRequest req = new ApplicationRequest("A", "a@test.com", "https://cv.com/a.pdf");

        assertThatThrownBy(() -> applicationService.apply(1L, req))
                .isInstanceOf(BadRequestException.class);
        verify(applicationRepository, never()).save(any());
    }

    @Test
    void apply_shouldThrowConflict_whenEmailAlreadyAppliedForSameJob() {
        Job openJob = Job.builder().id(1L).status(JobStatus.OPEN).build();
        when(jobRepository.findById(1L)).thenReturn(Optional.of(openJob));
        when(applicationRepository.existsByJobIdAndEmailIgnoreCase(1L, "a@test.com")).thenReturn(true);
        ApplicationRequest req = new ApplicationRequest("A", "a@test.com", "https://cv.com/a.pdf");

        assertThatThrownBy(() -> applicationService.apply(1L, req))
                .isInstanceOf(ConflictException.class);
        verify(applicationRepository, never()).save(any());
    }
}
