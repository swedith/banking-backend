package com.bank.transaction_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.bank.transaction_service.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccountId(Long accountId);
}
