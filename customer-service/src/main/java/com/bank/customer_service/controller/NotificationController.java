package com.bank.customer_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bank.customer_service.model.Notification;
import com.bank.customer_service.service.NotificationService;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    @PostMapping
    public Notification create(@RequestBody Notification notification) {
        return notificationService.create(notification);
    }

    @GetMapping
    public List<Notification> getAll() {
        return notificationService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Notification> getById(@PathVariable Long id) {
        return notificationService.getById(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<Notification> getByCustomerId(@PathVariable Long customerId) {
        return notificationService.getByCustomerId(customerId);
    }

    @PutMapping("/read/{id}")
    public void markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
    }
}