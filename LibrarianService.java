package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Librarian;
import com.example.demospringboot.repository.LibrarianRepository;

@Service
public class LibrarianService {

    @Autowired
    private LibrarianRepository repo;

    public List<Librarian> findAll() {
        return repo.findAll();
    }

    public Librarian findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void save(Librarian l) {
        repo.save(l);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
