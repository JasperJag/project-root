package com.example.project.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Advisor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private String email;

    @OneToMany(mappedBy = "advisor", cascade = CascadeType.ALL)
    private List<Client> clients;

    public Advisor(Long id, String name, String email, List<Client> clients) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.clients = clients;
    }

    public Advisor() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Client> getClients() { return clients; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setClients(List<Client> clients) { this.clients = clients; }
}