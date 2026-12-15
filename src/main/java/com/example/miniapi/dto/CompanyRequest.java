package com.example.miniapi.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record CompanyRequest (
    @NotBlank(message = "Tên công ty không được để trống")
    String name,
    @NotBlank(message = "Địa chỉ không được để trống")
    String address,
    @URL(message = "URL không hợp lệ")
    String website
){}
