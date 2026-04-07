package com.example.project.controller;

import com.example.project.entity.Advisor;
import com.example.project.service.AdvisorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/advisors")
public class AdvisorController {

    private final AdvisorService service;

    public AdvisorController(AdvisorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Advisor> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Advisor create(@RequestBody Advisor advisor) {
        return service.save(advisor);
    }
}