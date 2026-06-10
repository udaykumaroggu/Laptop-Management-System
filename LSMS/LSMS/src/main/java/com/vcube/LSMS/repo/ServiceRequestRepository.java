package com.vcube.LSMS.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vcube.LSMS.model.ServiceRequest;

public interface ServiceRequestRepository 
        extends JpaRepository<ServiceRequest, Long> {
}