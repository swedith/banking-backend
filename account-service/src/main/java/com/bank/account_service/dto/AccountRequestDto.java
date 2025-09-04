package com.bank.account_service.dto;

import java.math.BigDecimal;

public class AccountRequestDto {
    private Long customerId;
    private BigDecimal balance;
    private String accountType;

    // Getters and setters
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
}
