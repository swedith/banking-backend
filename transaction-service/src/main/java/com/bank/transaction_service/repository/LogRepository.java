package com.bank.transaction_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.bank.transaction_service.model.Log;

public interface LogRepository extends JpaRepository<Log, Long> {
    List<Log> findByAction(String action);
}