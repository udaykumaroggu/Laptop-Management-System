package com.vcube.LSMS.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.vcube.LSMS.model.ServiceRequest;
import com.vcube.LSMS.repo.CustomerRepository;
import com.vcube.LSMS.repo.ServiceRequestRepository;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ServiceController {

    public ServiceRequestRepository serviceRequestRepository;
    public CustomerRepository customerRepository;

    @GetMapping("/service")
    public String showServiceForm(Model model) {
        model.addAttribute("ServiceRequest", new ServiceRequest());
        model.addAttribute("customers", customerRepository.findAll());
        return "service";
    }

    @PostMapping("/services/save")
    public String saveService(@ModelAttribute ServiceRequest serviceRequest) {
    	serviceRequestRepository.save(serviceRequest);
        return "redirect:/service";
    }
}
