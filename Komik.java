package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "komik")
public class Komik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String judul;
    private String pengarang;
    private int volume;
    private int stok;

    public Komik() {}

    public Long getId() { return id; }
    public String getJudul() { return judul; }
    public String getPengarang() { return pengarang; }
    public int getVolume() { return volume; }
    public int getStok() { return stok; }

    public void setId(Long id) { this.id = id; }
    public void setJudul(String judul) { this.judul = judul; }
    public void setPengarang(String pengarang) { this.pengarang = pengarang; }
    public void setVolume(int volume) { this.volume = volume; }
    public void setStok(int stok) { this.stok = stok; }
}
