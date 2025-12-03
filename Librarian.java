package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "librarian")
public class Librarian {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;
    private String username;
    private String email;

    public Librarian() {}

    public Long getId() { return id; }
    public String getNama() { return nama; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }

    public void setId(Long id) { this.id = id; }
    public void setNama(String nama) { this.nama = nama; }
    public void setUsername(String username) { this.username = username; }
    public void setEmail(String email) { this.email = email; }
}
