package com.example.project.controller;

import com.example.project.entity.Client;
import com.example.project.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @GetMapping
    public List<Client> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Client create(@RequestBody Client client) {
        return service.save(client);
    }
}