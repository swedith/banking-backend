package com.bank.customer_service.service;

import com.bank.customer_service.dto.CustomerResponseDto;
import com.bank.customer_service.model.Customer;
import com.bank.customer_service.repository.CustomerRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import com.bank.customer_service.dto.CustomerRequestDto;
import com.bank.customer_service.dto.CustomerResponseDto;
import java.util.stream.Collectors;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    @Autowired
    private ObjectMapper objectMapper;

    public CustomerResponseDto createCustomer(CustomerRequestDto requestDto) {
        Customer customer = new Customer();
        customer.setName(requestDto.getName());
        customer.setEmail(requestDto.getEmail());
        customer.setMobile(requestDto.getMobile());
        Customer saved = customerRepository.save(customer);

        CustomerResponseDto responseDto = new CustomerResponseDto();
        responseDto.setCustomerId(saved.getId());
        responseDto.setName(saved.getName());
        responseDto.setEmail(saved.getEmail());
        responseDto.setMobile(saved.getMobile());

        String eventJson = null;
        try {
            eventJson = objectMapper.writeValueAsString(responseDto);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        System.out.println(eventJson + "sent");
        //String event = String.format("{\"customerId\":%d,\"name\":%s,\"email\":%s,\"mobile\":%s}", saved.getId(), saved.getName(), saved.getEmail(),saved.getMobile());
        kafkaTemplate.send("customer-created", eventJson);

        return responseDto;
    }
    private CustomerResponseDto toResponseDto(Customer customer) {
        CustomerResponseDto dto = new CustomerResponseDto();
        dto.setCustomerId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setMobile(customer.getMobile());
        return dto;
    }


    public List<CustomerResponseDto> getAll() {
        return customerRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public Optional<CustomerResponseDto> getById(Long id) {
        return customerRepository.findById(id)
                .map(this::toResponseDto);
    }

    public boolean delete(Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
