package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demospringboot.entity.Komik;
import com.example.demospringboot.service.KomikService;

@Controller
@RestController
@RequestMapping("/api/komik")
public class KomikController {

    @Autowired
    private KomikService komikService;

    @PostMapping("/komik/save")
    public String save(Komik k) {
        komikService.save(k);
        return "redirect:/dashboard";
    }
}
