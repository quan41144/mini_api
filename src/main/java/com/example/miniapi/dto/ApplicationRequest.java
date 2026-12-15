package com.example.miniapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record ApplicationRequest(
        @NotBlank(message = "Họ tên không được để trống")
        String fullName,
        @NotBlank(message = "Email không được để trống")
        @Email(message = "Email không đúng định dạng")
        String email,
        @NotBlank(message = "Link CV không được để trống")
        @URL(message = "URL không hợp lệ")
        String linkCV
) {}