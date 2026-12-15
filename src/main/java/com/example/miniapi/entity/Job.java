package com.example.miniapi.entity;

import com.example.miniapi.common.JobStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private Long id;
    @Column(nullable = false, columnDefinition = "text")
    private String title;
    @Column(nullable = false, columnDefinition = "text")
    private String description;
    @Column(name = "salary_min", nullable = false, precision = 15, scale = 2)
    private BigDecimal salaryMin;
    @Column(name = "salary_max", nullable = false, precision = 15, scale = 2)
    private BigDecimal salaryMax;
    @Column(nullable = false, columnDefinition = "text")
    private String address;
    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private JobStatus status;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void prePersist() {
        if (this.status == null) this.status = JobStatus.OPEN;
        if (this.createdAt == null) this.createdAt = LocalDateTime.now();
    }
}
