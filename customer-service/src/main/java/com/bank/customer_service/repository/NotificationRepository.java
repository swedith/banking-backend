package com.bank.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.bank.customer_service.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByCustomerId(Long customerId);
}