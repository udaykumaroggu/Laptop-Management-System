package com.vcube.LSMS.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vcube.LSMS.model.ServiceRequest;
import com.vcube.LSMS.repo.ServiceRequestRepository;

@Service
public class ServiceRequestService {

    private final ServiceRequestRepository repo;

    // Constructor Injection (MANUAL)
    public ServiceRequestService(ServiceRequestRepository repo) {
        this.repo = repo;
    }

    public List<ServiceRequest> getAll() {
        return repo.findAll();
    }

    public void save(ServiceRequest request) {
        request.setStatus("Pending");
        request.setRequestDate(LocalDate.now());
        repo.save(request);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}