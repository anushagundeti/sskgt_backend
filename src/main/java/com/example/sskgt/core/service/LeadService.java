package com.example.sskgt.core.service;

import com.example.sskgt.api.dto.LeadRequestDTO;
import com.example.sskgt.core.model.Lead;
import com.example.sskgt.core.repository.LeadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LeadService {

    private final LeadRepository repo;

    public LeadService(LeadRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Lead create(LeadRequestDTO req) {
        Lead lead = new Lead();
        lead.setFirstName(req.getFirstName());
        lead.setLastName(req.getLastName());
        lead.setEmail(req.getEmail());
        lead.setSubject(req.getSubject());
        lead.setMessage(req.getMessage());
        // status & createdAt set by defaults
        return repo.save(lead);
    }
}
