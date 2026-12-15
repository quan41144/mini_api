package com.example.miniapi.controller;

import com.example.miniapi.dto.ApplicationRequest;
import com.example.miniapi.dto.ApplicationResponse;
import com.example.miniapi.service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobs/{jobId}/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse apply(@PathVariable Long jobId, @Valid @RequestBody ApplicationRequest req) {
        return applicationService.apply(jobId, req);
    }
}
