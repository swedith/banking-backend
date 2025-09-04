package com.bank.account_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.bank.account_service.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findByCustomerId(Long customerId);
}
