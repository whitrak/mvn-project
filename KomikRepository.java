package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringboot.entity.Komik;

public interface KomikRepository extends JpaRepository<Komik, Long> {}
