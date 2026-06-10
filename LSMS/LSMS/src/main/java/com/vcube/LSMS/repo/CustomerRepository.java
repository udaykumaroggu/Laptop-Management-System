package com.vcube.LSMS.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.LSMS.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}