package com.example.miniapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record CompanyRequest (
    @NotBlank(message = "Tên công ty không được để trống")
    @Size(max = 200, message = "Tên công ty tối đa 200 ký tự")
    String name,
    @NotBlank(message = "Địa chỉ không được để trống")
    String address,
    @NotBlank(message = "Website không được để trống")
    @URL(message = "URL không hợp lệ")
    String website
){}
