package com.bank.account_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.*;
import com.bank.account_service.model.Account;
import com.bank.account_service.service.AccountService;

import java.util.List;
import java.util.Optional;
import com.bank.account_service.dto.AccountRequestDto;
import com.bank.account_service.dto.AccountResponseDto;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    @Autowired
    private AccountService accountService;
    @Configuration
    public static class RestTemplateConfig {
        @Bean
        public RestTemplate restTemplate() {
            return new RestTemplate();
        }
    }

    @PostMapping
    public AccountResponseDto addAccount(@RequestBody AccountRequestDto dto) {
        return accountService.createAccount(dto);
    }

    @GetMapping("/{id}")
    public AccountResponseDto getAccount(@PathVariable Long id) {
        return accountService.getAccount(id);
    }
}
