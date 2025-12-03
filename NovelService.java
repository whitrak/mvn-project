package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Novel;
import com.example.demospringboot.repository.NovelRepository;

@Service
public class NovelService {

    @Autowired
    private NovelRepository novelRepository;

    public List<Novel> findAll() {
        return novelRepository.findAll();
    }

    public Novel get(Long id) {
        return novelRepository.findById(id).orElse(null);
    }

    public Novel save(Novel n) {
        return novelRepository.save(n);
    }

    public void delete(Long id) {
        novelRepository.deleteById(id);
    }
}
