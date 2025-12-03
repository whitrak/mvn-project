package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "borrower")
public class Borrower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(name = "kode_member")
    private String kodeMember;

    @Column(name = "no_anggota")
    private String noAnggota;

    public Borrower() {}

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getKodeMember() { return kodeMember; }
    public String getNoAnggota() { return noAnggota; }

    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setKodeMember(String kodeMember) { this.kodeMember = kodeMember; }
    public void setNoAnggota(String noAnggota) { this.noAnggota = noAnggota; }
}
