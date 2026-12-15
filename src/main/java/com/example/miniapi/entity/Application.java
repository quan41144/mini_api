package com.example.miniapi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "applications", uniqueConstraints = {@UniqueConstraint(name = "uq_application_job_email", columnNames = {"job_id", "email"})})
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;
    @Column(name = "full_name", nullable = false, length = 200)
    private String fullName;
    @Column(name = "email", nullable = false, length = 200)
    private String email;
    @Column(name = "link_cv", nullable = false, columnDefinition = "text")
    private String linkCV;
    @Column(name = "application_date", nullable = false, updatable = false)
    private LocalDateTime applicationDate;

    @PrePersist
    public void prePersist() {
        if (this.applicationDate == null) {
            this.applicationDate = LocalDateTime.now();
        }
    }
}
