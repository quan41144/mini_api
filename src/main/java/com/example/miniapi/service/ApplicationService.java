package com.example.miniapi.service;

import com.example.miniapi.dto.ApplicationRequest;
import com.example.miniapi.dto.ApplicationResponse;

public interface ApplicationService {
    ApplicationResponse apply(Long jobIdd, ApplicationRequest req);
}
