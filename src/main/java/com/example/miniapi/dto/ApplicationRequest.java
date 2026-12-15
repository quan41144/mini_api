package com.example.miniapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record ApplicationRequest(
        @NotBlank(message = "Họ tên không được để trống")
        @Size(max = 200, message = "Họ tên tối đa 200 ký tự")
        String fullName,
        @NotBlank(message = "Email không được để trống")
        @Email(message = "Email không đúng định dạng")
        @Size(max = 200, message = "Email tối đa 200 ký tự")
        String email,
        @NotBlank(message = "Link CV không được để trống")
        @URL(message = "URL không hợp lệ")
        String linkCV
) {}