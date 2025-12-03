package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Borrower;
import com.example.demospringboot.repository.BorrowerRepository;

@Service
public class BorrowerService {

    @Autowired
    private BorrowerRepository repo;

    public List<Borrower> findAll() {
        return repo.findAll();
    }

    public void save(Borrower b) {
        repo.save(b);
    }

    public Borrower findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
