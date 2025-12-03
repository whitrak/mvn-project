package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Komik;
import com.example.demospringboot.repository.KomikRepository;

@Service
public class KomikService {

    @Autowired
    private KomikRepository komikRepository;

    public List<Komik> findAll() {
        return komikRepository.findAll();
    }

    public Komik get(Long id) {
        return komikRepository.findById(id).orElse(null);
    }

    public Komik save(Komik k) {
        return komikRepository.save(k);
    }

    public void delete(Long id) {
        komikRepository.deleteById(id);
    }
}
