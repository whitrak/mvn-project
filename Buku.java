package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Buku {

    @Id
    private Long id;
    private String judul;
    private String penulis;
    private String penerbit; // field yang hilang biasanya

    // Getter & Setter
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }
    public String getPenulis() {
        return penulis;
    }
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    public String getPenerbit() {
        return penerbit;
    }
    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }
}
