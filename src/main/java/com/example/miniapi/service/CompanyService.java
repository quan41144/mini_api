package com.example.miniapi.service;

import com.example.miniapi.dto.CompanyRequest;
import com.example.miniapi.dto.CompanyResponse;
import com.example.miniapi.entity.Company;

import java.util.List;

public interface CompanyService {
    CompanyResponse create(CompanyRequest req);
    List<CompanyResponse> getAll();
    CompanyResponse getById(Long id);
    CompanyResponse update(Long id, CompanyRequest req);
    void delete(Long id);
}
