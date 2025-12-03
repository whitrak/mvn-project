package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "novel")
public class Novel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String judul;
    private String penulis;
    private String genre;
    private int halaman;
    private int stok;

    public Novel() {}

    public Long getId() { return id; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public String getGenre() { return genre; }
    public int getHalaman() { return halaman; }
    public int getStok() { return stok; }

    public void setId(Long id) { this.id = id; }
    public void setJudul(String judul) { this.judul = judul; }
    public void setPenulis(String penulis) { this.penulis = penulis; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setHalaman(int halaman) { this.halaman = halaman; }
    public void setStok(int stok) { this.stok = stok; }
}
