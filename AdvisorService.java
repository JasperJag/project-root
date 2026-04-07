package com.example.project.service;

import com.example.project.entity.Advisor;
import com.example.project.repository.AdvisorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdvisorService {

    private final AdvisorRepository repo;

    public AdvisorService(AdvisorRepository repo) {
        this.repo = repo;
    }

    public List<Advisor> getAll() {
        return repo.findAll();
    }

    public Advisor save(Advisor advisor) {
        return repo.save(advisor);
    }
}