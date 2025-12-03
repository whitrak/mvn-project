package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Buku;
import com.example.demospringboot.repository.BukuRepository;

@Service
public class BukuService {

    @Autowired
    private BukuRepository repo;

    public List<Buku> findAll() {
        return repo.findAll();
    }

    // SAVE = tambah + edit
    public void save(Buku b) {
        repo.save(b);
    }

    public Buku findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
