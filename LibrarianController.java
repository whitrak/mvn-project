package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demospringboot.entity.Librarian;
import com.example.demospringboot.service.LibrarianService;

@Controller
@RestController
@RequestMapping("/api/librarian")
public class LibrarianController {

    @Autowired
    private LibrarianService librarianService;

    @PostMapping("/librarian/add")
    public String add(Librarian l) {
        librarianService.save(l);
        return "redirect:/dashboard";
    }
}
