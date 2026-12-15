package com.example.miniapi.dto;

import com.example.miniapi.common.JobStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record JobRequest(
        @NotBlank(message = "Tiêu đề không được để trống")
        String title,
        @NotBlank(message = "Mô tả không được để trống")
        String description,
        @NotNull(message = "Lương tối thiểu không được để trống")
        @DecimalMin(value = "0.0", inclusive = true, message = "Lương tối thiểu phải >= 0")
        BigDecimal salaryMin,
        @NotNull(message = "Lương tối đa không được để trống")
        @DecimalMin(value = "0.0", inclusive = true, message = "Lương tối đa phải >= 0")
        BigDecimal salaryMax,
        @NotBlank(message = "Địa điểm không được để trống")
        String address,
        JobStatus status,
        @NotNull(message = "Id công ty không được để trống")
        Long companyId
) {}
