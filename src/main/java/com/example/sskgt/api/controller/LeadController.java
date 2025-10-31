package com.example.sskgt.api.controller;

import com.example.sskgt.api.dto.LeadRequestDTO;
import com.example.sskgt.core.model.Lead;
import com.example.sskgt.core.service.LeadService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leads")

public class LeadController {



    private final LeadService service;

    public LeadController(LeadService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Lead> create(@Valid @RequestBody LeadRequestDTO request) {
        Lead saved = service.create(request);
        return ResponseEntity.ok(saved);
    }
}
