package com.bank.transaction_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.bank.transaction_service.repository.LogRepository;
import com.bank.transaction_service.model.Log;

@Service
public class LogService {
    @Autowired
    private LogRepository repo;

    public Log create(Log log) {
        return repo.save(log);
    }

    public List<Log> getAll() {
        return repo.findAll();
    }

    public Optional<Log> getById(Long id) {
        return repo.findById(id);
    }

    public List<Log> getByAction(String action) {
        return repo.findByAction(action);
    }
}
