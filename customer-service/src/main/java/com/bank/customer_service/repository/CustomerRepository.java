package com.bank.customer_service.repository;

import com.bank.customer_service.dto.CustomerResponseDto;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bank.customer_service.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Optionally, define custom methods
}
