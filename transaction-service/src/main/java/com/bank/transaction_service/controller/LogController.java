package com.bank.transaction_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bank.transaction_service.service.LogService;
import com.bank.transaction_service.model.Log;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/logs")
public class LogController {
    @Autowired
    private LogService logService;

    @PostMapping
    public Log create(@RequestBody Log log) {
        return logService.create(log);
    }

    @GetMapping
    public List<Log> getAll() {
        return logService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Log> getById(@PathVariable Long id) {
        return logService.getById(id);
    }

    @GetMapping("/action/{action}")
    public List<Log> getByAction(@PathVariable String action) {
        return logService.getByAction(action);
    }
}