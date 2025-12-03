package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Librarian;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibrarianRepository extends JpaRepository<Librarian, Long> {}
