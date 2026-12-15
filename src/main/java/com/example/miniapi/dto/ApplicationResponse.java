package com.example.miniapi.dto;

import com.example.miniapi.entity.Application;

import java.time.LocalDateTime;

public record ApplicationResponse(
        Long id,
        Long jobId,
        String fullName,
        String email,
        String linkCV,
        LocalDateTime appliedAt
) {
    public static ApplicationResponse from(Application a) {
        return new ApplicationResponse(
                a.getId(), a.getJob().getId(), a.getFullName(),
                a.getEmail(), a.getLinkCV(), a.getApplicationDate()
        );
    }
}
