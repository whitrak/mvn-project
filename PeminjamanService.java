package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Peminjaman;
import com.example.demospringboot.repository.PeminjamanRepository;

@Service
public class PeminjamanService {

    @Autowired
    private PeminjamanRepository repo;

    public List<Peminjaman> findAll() {
        return repo.findAll();
    }

    public void save(Peminjaman p) {
        repo.save(p);
    }

    public Peminjaman findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
