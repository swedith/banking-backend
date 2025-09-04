package com.bank.customer_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.bank.customer_service.model.Notification;
import com.bank.customer_service.repository.NotificationRepository;

@Service
public class NotificationService {
    @Autowired
    private NotificationRepository repo;

    public Notification create(Notification notification) {
        return repo.save(notification);
    }

    public List<Notification> getAll() {
        return repo.findAll();
    }

    public List<Notification> getByCustomerId(Long customerId) {
        return repo.findByCustomerId(customerId);
    }

    public Optional<Notification> getById(Long id) {
        return repo.findById(id);
    }

    public void markAsRead(Long id) {
        repo.findById(id).ifPresent(notification -> {
//            notification.setRead(true);
            repo.save(notification);
        });
    }
}