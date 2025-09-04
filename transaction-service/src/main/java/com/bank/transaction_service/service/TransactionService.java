package com.bank.transaction_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.transaction_service.model.Transaction;
import com.bank.transaction_service.repository.TransactionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;

    public Transaction create(Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAll() {
        return transactionRepository.findAll();
    }

    public Optional<Transaction> getById(Long id) {
        return transactionRepository.findById(id);
    }

    public List<Transaction> getByAccountId(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    public void delete(Long id) {
        transactionRepository.deleteById(id);
    }
}
