package com.example.miniapi.service.impl;

import com.example.miniapi.dto.CompanyRequest;
import com.example.miniapi.dto.CompanyResponse;
import com.example.miniapi.entity.Company;
import com.example.miniapi.exception.ResourceNotFoundException;
import com.example.miniapi.repository.CompanyRepository;
import com.example.miniapi.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;
    @Override
    @Transactional
    public CompanyResponse create(CompanyRequest req) {
        Company company = Company.builder()
                .name(req.name().trim())
                .address(req.address().trim())
                .website(req.website())
                .build();
        return CompanyResponse.from(companyRepository.save(company));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyResponse> getAll() {
        return companyRepository.findAll().stream().map(CompanyResponse::from).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyResponse getById(Long id) {
        return CompanyResponse.from(findEntity(id));
    }

    @Override
    @Transactional
    public CompanyResponse update(Long id, CompanyRequest req) {
        Company company = findEntity(id);
        company.setName(req.name().trim());
        company.setAddress(req.address().trim());
        company.setWebsite(req.website());
        return CompanyResponse.from(companyRepository.save(company));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Company company = findEntity(id);
        companyRepository.delete(company);
    }
    private Company findEntity(Long id) {
        return companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy công ty có ID: " + id));
    }
}
